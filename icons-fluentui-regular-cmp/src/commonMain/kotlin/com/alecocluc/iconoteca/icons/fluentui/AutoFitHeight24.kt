package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AutoFitHeight24: ImageVector
    get() {
        if (_AutoFitHeight24 != null) {
            return _AutoFitHeight24!!
        }
        _AutoFitHeight24 = ImageVector.Builder(
            name = "AutoFitHeight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(3.47f, 11.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(1.22f, 1.22f)
                verticalLineTo(8.56f)
                lineToRelative(-1.22f, 1.22f)
                lineToRelative(-0.08f, 0.07f)
                arcTo(0.75f, 0.75f, 0f, false, true, 9.15f, 8.8f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(2.37f, -2.37f)
                curveToRelative(0.12f, -0.2f, 0.37f, -0.35f, 0.66f, -0.35f)
                curveToRelative(0.25f, 0f, 0.48f, 0.1f, 0.61f, 0.28f)
                lineToRelative(0.05f, 0.07f)
                lineToRelative(2.37f, 2.37f)
                lineToRelative(0.07f, 0.08f)
                curveToRelative(0.2f, 0.27f, 0.2f, 0.62f, 0.01f, 0.89f)
                lineToRelative(-0.08f, 0.1f)
                lineToRelative(-0.08f, 0.06f)
                curveToRelative(-0.26f, 0.2f, -0.62f, 0.2f, -0.88f, 0.01f)
                lineToRelative(-0.1f, -0.08f)
                lineTo(13f, 8.56f)
                verticalLineTo(15.44f)
                lineToRelative(1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.68f, 0.08f, 0.98f)
                lineToRelative(-0.08f, 0.08f)
                lineToRelative(-2.36f, 2.37f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -0.67f, 0.35f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -0.66f, -0.35f)
                lineToRelative(-2.37f, -2.37f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(5f, 20.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _AutoFitHeight24!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFitHeight24: ImageVector? = null
