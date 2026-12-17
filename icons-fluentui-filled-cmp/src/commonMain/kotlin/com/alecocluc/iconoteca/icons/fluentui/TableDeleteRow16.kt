package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableDeleteRow16: ImageVector
    get() {
        if (_TableDeleteRow16 != null) {
            return _TableDeleteRow16!!
        }
        _TableDeleteRow16 = ImageVector.Builder(
            name = "TableDeleteRow16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 2.5f)
                verticalLineTo(2f)
                close()
                moveToRelative(8f, 3f)
                horizontalLineTo(6f)
                verticalLineTo(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14f, 2.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(3f, 8.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(10f, 11f)
                verticalLineToRelative(3f)
                horizontalLineTo(6f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-5f, 3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 13.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(4.85f, -7.85f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(8.71f, 8f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8f, 8.71f)
                lineTo(6.85f, 9.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(7.29f, 8f)
                lineTo(6.15f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(8f, 7.29f)
                lineToRelative(1.15f, -1.14f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(14.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-3.38f)
                arcToRelative(1.48f, 1.48f, 0f, false, false, -0.07f, -0.07f)
                lineTo(10.12f, 8f)
                lineToRelative(0.44f, -0.44f)
                lineToRelative(0.06f, -0.06f)
                horizontalLineTo(14f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveToRelative(-9.05f, 0.43f)
                lineToRelative(-0.07f, 0.07f)
                horizontalLineTo(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.38f)
                lineToRelative(0.06f, 0.06f)
                lineToRelative(0.44f, 0.44f)
                lineToRelative(-0.43f, 0.43f)
                close()
            }
        }.build()
        return _TableDeleteRow16!!
    }

@Suppress("ObjectPropertyName")
private var _TableDeleteRow16: ImageVector? = null
