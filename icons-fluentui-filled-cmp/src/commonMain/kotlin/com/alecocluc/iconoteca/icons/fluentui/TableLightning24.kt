package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableLightning24: ImageVector
    get() {
        if (_TableLightning24 != null) {
            return _TableLightning24!!
        }
        _TableLightning24 = ImageVector.Builder(
            name = "TableLightning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 21f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.36f, -2.14f)
                lineToRelative(0.88f, -1.86f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(5f)
                close()
                moveTo(21f, 9.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(-4.68f)
                curveToRelative(-0.11f, 0f, -0.22f, 0.01f, -0.32f, 0.03f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-6.5f, 0f)
                verticalLineToRelative(3.34f)
                lineToRelative(-0.78f, 1.66f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                close()
                moveTo(21f, 8f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(16f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-6.5f, -5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                close()
                moveTo(8f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                close()
                moveTo(3f, 9.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(3f)
                close()
                moveTo(3f, 16f)
                verticalLineToRelative(1.75f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineTo(8f)
                verticalLineToRelative(-5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(13.32f, -4f)
                horizontalLineToRelative(4.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, 0.75f)
                lineTo(19.75f, 16f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.64f, 0f, 0.98f, 0.76f, 0.56f, 1.24f)
                lineToRelative(-4.82f, 5.51f)
                curveToRelative(-0.5f, 0.58f, -1.45f, 0.09f, -1.26f, -0.66f)
                lineTo(16.5f, 19f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, -0.71f)
                lineToRelative(2.82f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.46f, -0.29f)
                close()
            }
        }.build()
        return _TableLightning24!!
    }

@Suppress("ObjectPropertyName")
private var _TableLightning24: ImageVector? = null
