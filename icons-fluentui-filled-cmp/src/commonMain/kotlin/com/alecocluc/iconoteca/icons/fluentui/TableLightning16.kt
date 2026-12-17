package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableLightning16: ImageVector
    get() {
        if (_TableLightning16 != null) {
            return _TableLightning16!!
        }
        _TableLightning16 = ImageVector.Builder(
            name = "TableLightning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                verticalLineTo(2f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(6f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(2.17f)
                lineTo(6.5f, 10f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, 8f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, 0.8f, 0.64f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(0.47f)
                lineToRelative(-0.25f, 1f)
                horizontalLineTo(6f)
                close()
                moveTo(5f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, 5f)
                horizontalLineTo(2f)
                verticalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineTo(5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(9f, -6f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineTo(11f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-5.39f, 7f)
                curveToRelative(0.33f, 0f, 0.56f, 0.3f, 0.49f, 0.62f)
                lineToRelative(-0.44f, 1.74f)
                curveToRelative(-0.12f, 0.48f, 0.46f, 0.83f, 0.83f, 0.49f)
                lineToRelative(4.87f, -4.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.51f, -1.3f)
                horizontalLineToRelative(-0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, -0.66f)
                lineToRelative(0.56f, -1.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.66f)
                horizontalLineTo(9.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, 0.3f)
                lineToRelative(-2.08f, 5f)
                curveToRelative(-0.14f, 0.34f, 0.1f, 0.7f, 0.46f, 0.7f)
                horizontalLineToRelative(1.11f)
                close()
            }
        }.build()
        return _TableLightning16!!
    }

@Suppress("ObjectPropertyName")
private var _TableLightning16: ImageVector? = null
