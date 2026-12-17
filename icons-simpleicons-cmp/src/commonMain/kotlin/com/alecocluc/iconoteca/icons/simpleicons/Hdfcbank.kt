package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hdfcbank: ImageVector
    get() {
        if (_Hdfcbank != null) {
            return _Hdfcbank!!
        }
        _Hdfcbank = ImageVector.Builder(
            name = "Hdfcbank",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.572f, 0f)
                verticalLineToRelative(10.842f)
                horizontalLineToRelative(3.712f)
                verticalLineTo(4.485f)
                horizontalLineToRelative(6.381f)
                verticalLineTo(0f)
                close()
                moveToRelative(12.413f, 0f)
                verticalLineToRelative(4.485f)
                horizontalLineToRelative(6.383f)
                verticalLineToRelative(6.357f)
                horizontalLineToRelative(4.06f)
                verticalLineTo(0f)
                close()
                moveToRelative(-4.64f, 8.53f)
                verticalLineToRelative(6.938f)
                horizontalLineToRelative(6.963f)
                verticalLineTo(8.53f)
                close()
                moveTo(0.572f, 13.153f)
                verticalLineTo(24f)
                horizontalLineToRelative(10.093f)
                verticalLineToRelative(-4.486f)
                horizontalLineToRelative(-6.38f)
                verticalLineToRelative(-6.361f)
                close()
                moveToRelative(18.796f, 0f)
                verticalLineToRelative(6.361f)
                horizontalLineToRelative(-6.383f)
                verticalLineTo(24f)
                horizontalLineToRelative(10.443f)
                verticalLineTo(13.153f)
                close()
            }
        }.build()
        return _Hdfcbank!!
    }

@Suppress("ObjectPropertyName")
private var _Hdfcbank: ImageVector? = null
