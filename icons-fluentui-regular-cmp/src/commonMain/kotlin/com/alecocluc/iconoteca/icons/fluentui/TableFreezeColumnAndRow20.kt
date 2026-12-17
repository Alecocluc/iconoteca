package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableFreezeColumnAndRow20: ImageVector
    get() {
        if (_TableFreezeColumnAndRow20 != null) {
            return _TableFreezeColumnAndRow20!!
        }
        _TableFreezeColumnAndRow20 = ImageVector.Builder(
            name = "TableFreezeColumnAndRow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveTo(8f, 16f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-3f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.78f, 0f, 1.42f, -0.6f, 1.5f, -1.36f)
                verticalLineTo(13f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-1f, -4f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(4f, -4f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                close()
                moveTo(5.5f, 16f)
                horizontalLineTo(7f)
                verticalLineTo(7f)
                horizontalLineToRelative(9f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.78f, -0.6f, -1.42f, -1.36f, -1.5f)
                horizontalLineTo(5.5f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineToRelative(9.14f)
                curveToRelative(0f, 0.78f, 0.6f, 1.42f, 1.36f, 1.5f)
                horizontalLineToRelative(0.14f)
                close()
            }
        }.build()
        return _TableFreezeColumnAndRow20!!
    }

@Suppress("ObjectPropertyName")
private var _TableFreezeColumnAndRow20: ImageVector? = null
