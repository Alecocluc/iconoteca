package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonTentative16: ImageVector
    get() {
        if (_PersonTentative16 != null) {
            return _PersonTentative16!!
        }
        _PersonTentative16 = ImageVector.Builder(
            name = "PersonTentative16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                curveToRelative(0f, 1.8f, 1.55f, 3.65f, 4.22f, 3.96f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.72f, -1.16f)
                curveTo(3.88f, 12.33f, 3f, 11.13f, 3f, 10f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.7f)
                curveToRelative(0.1f, -0.35f, 0.24f, -0.68f, 0.4f, -1f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 8f, 2f, 8.67f, 2f, 9.5f)
                verticalLineToRelative(0.5f)
                close()
                moveToRelative(7.75f, -5.75f)
                curveToRelative(0f, 0.29f, -0.04f, 0.56f, -0.12f, 0.82f)
                curveToRelative(-0.49f, 0.08f, -0.95f, 0.22f, -1.39f, 0.41f)
                arcTo(1.74f, 1.74f, 0f, false, false, 7f, 2.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0.4f, 3.45f)
                curveToRelative(-0.4f, 0.28f, -0.76f, 0.6f, -1.07f, 0.97f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 3.42f, -2.67f)
                close()
                moveTo(10.5f, 6f)
                horizontalLineToRelative(0.28f)
                lineToRelative(-4.77f, 4.78f)
                lineTo(6f, 10.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 10.5f, 6f)
                close()
                moveToRelative(-3.52f, 7.3f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.74f, -1.34f)
                lineToRelative(5.61f, -5.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, -0.12f)
                curveToRelative(0.5f, 0.17f, 0.95f, 0.42f, 1.36f, 0.74f)
                lineToRelative(-6.33f, 6.33f)
                close()
                moveToRelative(7.78f, -4.26f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -0.74f, -1.35f)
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
        return _PersonTentative16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTentative16: ImageVector? = null
