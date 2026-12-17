package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonTentative20: ImageVector
    get() {
        if (_PersonTentative20 != null) {
            return _PersonTentative20!!
        }
        _PersonTentative20 = ImageVector.Builder(
            name = "PersonTentative20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(2f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(6.26f)
                curveToRelative(-0.26f, 0.3f, -0.48f, 0.64f, -0.66f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                curveToRelative(0f, 1.3f, 0.62f, 2.28f, 1.67f, 2.95f)
                arcTo(8.16f, 8.16f, 0f, false, false, 9f, 17f)
                lineToRelative(0.6f, -0.01f)
                curveToRelative(0.17f, 0.34f, 0.37f, 0.66f, 0.61f, 0.95f)
                curveToRelative(-0.4f, 0.04f, -0.8f, 0.06f, -1.21f, 0.06f)
                arcToRelative(9.14f, 9.14f, 0f, false, true, -4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, true, 2f, 13f)
                close()
                moveToRelative(12.5f, -3f)
                horizontalLineToRelative(0.28f)
                lineToRelative(-4.77f, 4.78f)
                lineToRelative(-0.01f, -0.28f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, -4.5f)
                close()
                moveToRelative(-3.52f, 7.3f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.74f, -1.34f)
                lineToRelative(5.61f, -5.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, -0.12f)
                curveToRelative(0.5f, 0.17f, 0.95f, 0.42f, 1.36f, 0.74f)
                lineToRelative(-6.33f, 6.33f)
                close()
                moveToRelative(7.78f, -4.26f)
                curveToRelative(-0.17f, -0.5f, -0.43f, -0.95f, -0.74f, -1.35f)
                lineToRelative(-6.33f, 6.33f)
                curveToRelative(0.4f, 0.32f, 0.87f, 0.57f, 1.37f, 0.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, -0.11f)
                lineToRelative(5.6f, -5.61f)
                close()
                moveToRelative(-4.54f, 5.95f)
                lineToRelative(0.28f, 0.01f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.78f)
                lineToRelative(-4.78f, 4.77f)
                close()
            }
        }.build()
        return _PersonTentative20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTentative20: ImageVector? = null
