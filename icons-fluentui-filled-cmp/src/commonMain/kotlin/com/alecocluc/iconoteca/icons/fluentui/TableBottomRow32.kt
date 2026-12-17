package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableBottomRow32: ImageVector
    get() {
        if (_TableBottomRow32 != null) {
            return _TableBottomRow32!!
        }
        _TableBottomRow32 = ImageVector.Builder(
            name = "TableBottomRow32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(14f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                horizontalLineTo(9f)
                close()
                moveToRelative(11f, 18f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(3f, 6f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                close()
                moveToRelative(-13f, -6f)
                verticalLineToRelative(6f)
                horizontalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _TableBottomRow32!!
    }

@Suppress("ObjectPropertyName")
private var _TableBottomRow32: ImageVector? = null
