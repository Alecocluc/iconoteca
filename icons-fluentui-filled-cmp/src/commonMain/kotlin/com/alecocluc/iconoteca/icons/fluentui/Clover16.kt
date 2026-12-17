package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Clover16: ImageVector
    get() {
        if (_Clover16 != null) {
            return _Clover16!!
        }
        _Clover16 = ImageVector.Builder(
            name = "Clover16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 1f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                close()
                moveToRelative(-7f, 0.02f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2.5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
                moveTo(4f, 14f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                close()
            }
        }.build()
        return _Clover16!!
    }

@Suppress("ObjectPropertyName")
private var _Clover16: ImageVector? = null
