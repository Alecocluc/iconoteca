package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableEdit20: ImageVector
    get() {
        if (_TableEdit20 != null) {
            return _TableEdit20!!
        }
        _TableEdit20 = ImageVector.Builder(
            name = "TableEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.45f, 13.2f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -2.64f, -2.65f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.37f, 1.5f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, 1.08f, 1.07f)
                lineToRelative(1.5f, -0.37f)
                curveToRelative(0.38f, -0.1f, 0.73f, -0.3f, 1.01f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                close()
                moveTo(15.1f, 9.83f)
                curveToRelative(0.53f, -0.53f, 1.21f, -0.8f, 1.9f, -0.84f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(3.94f)
                lineToRelative(2.1f, -2.1f)
                close()
                moveToRelative(-4.83f, 4.83f)
                lineTo(11.94f, 13f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1.22f)
                lineToRelative(0.21f, -0.85f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.48f)
                close()
                moveTo(12f, 12f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-5f, 0f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-4f, 1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(13f)
                close()
                moveToRelative(10f, -6f)
                horizontalLineToRelative(4f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineTo(13f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-1f, -4f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineTo(3f)
                horizontalLineToRelative(4f)
                close()
                moveTo(7f, 3f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _TableEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _TableEdit20: ImageVector? = null
