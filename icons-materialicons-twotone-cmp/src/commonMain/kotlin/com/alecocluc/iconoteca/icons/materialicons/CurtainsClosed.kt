package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CurtainsClosed: ImageVector
    get() {
        if (_CurtainsClosed != null) {
            return _CurtainsClosed!!
        }
        _CurtainsClosed = ImageVector.Builder(
            name = "CurtainsClosed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(14f)
                horizontalLineTo(6f)
                close()
                moveToRelative(9f, 0f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 19f)
                verticalLineTo(3f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(9f, 19f)
                horizontalLineTo(6f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineToRelative(-3f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(14f)
                close()
            }
        }.build()
        return _CurtainsClosed!!
    }

@Suppress("ObjectPropertyName")
private var _CurtainsClosed: ImageVector? = null
