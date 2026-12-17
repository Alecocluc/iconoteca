package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageMultipleOff20: ImageVector
    get() {
        if (_ImageMultipleOff20 != null) {
            return _ImageMultipleOff20!!
        }
        _ImageMultipleOff20 = ImageVector.Builder(
            name = "ImageMultipleOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.4f, 1.41f)
                arcTo(2.99f, 2.99f, 0f, false, false, 3f, 6f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.65f, 0.2f, 1.25f, 0.55f, 1.74f)
                lineTo(7.6f, 9.7f)
                arcToRelative(2f, 2f, 0f, false, true, 0.9f, -0.52f)
                lineToRelative(6.1f, 6.11f)
                curveToRelative(-0.58f, 0.44f, -1.3f, 0.7f, -2.09f, 0.7f)
                horizontalLineTo(5.76f)
                arcTo(3f, 3f, 0f, false, false, 8f, 17f)
                horizontalLineToRelative(4.5f)
                curveToRelative(1.06f, 0f, 2.04f, -0.37f, 2.8f, -0.98f)
                lineToRelative(1.85f, 1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(15.8f, 13.68f)
                lineToRelative(0.76f, 0.76f)
                curveToRelative(0.28f, -0.59f, 0.44f, -1.25f, 0.44f, -1.94f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -1f, -2.24f)
                verticalLineToRelative(6.74f)
                arcToRelative(3.56f, 3.56f, 0f, false, true, -0.2f, 1.18f)
                close()
                moveTo(5.22f, 3.1f)
                lineToRelative(9.68f, 9.68f)
                arcTo(3f, 3f, 0f, false, false, 15f, 12f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -0.78f, 0.1f)
                close()
                moveToRelative(7.28f, 3.4f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(1.24f, 7.95f)
                lineTo(9.7f, 10.4f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-4.03f, 4.04f)
                curveToRelative(0.5f, 0.34f, 1.1f, 0.55f, 1.74f, 0.55f)
                horizontalLineToRelative(6f)
                curveToRelative(0.65f, 0f, 1.25f, -0.2f, 1.74f, -0.55f)
                close()
            }
        }.build()
        return _ImageMultipleOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageMultipleOff20: ImageVector? = null
