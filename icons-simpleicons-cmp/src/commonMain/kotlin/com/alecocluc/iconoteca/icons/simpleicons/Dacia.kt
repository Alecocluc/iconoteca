package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dacia: ImageVector
    get() {
        if (_Dacia != null) {
            return _Dacia!!
        }
        _Dacia = ImageVector.Builder(
            name = "Dacia",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 8.646f)
                verticalLineToRelative(2.23f)
                horizontalLineToRelative(8.252f)
                verticalLineToRelative(2.248f)
                horizontalLineTo(0f)
                verticalLineToRelative(2.23f)
                horizontalLineToRelative(9.112f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0.489f, -0.201f)
                lineTo(12f, 12.819f)
                lineToRelative(2.399f, 2.334f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0.49f, 0.201f)
                horizontalLineTo(24f)
                verticalLineToRelative(-2.23f)
                horizontalLineToRelative(-8.252f)
                verticalLineToRelative(-2.248f)
                horizontalLineTo(24f)
                verticalLineToRelative(-2.23f)
                horizontalLineToRelative(-9.112f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, -0.489f, 0.201f)
                lineTo(12f, 11.181f)
                lineTo(9.601f, 8.847f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, -0.49f, -0.201f)
                close()
            }
        }.build()
        return _Dacia!!
    }

@Suppress("ObjectPropertyName")
private var _Dacia: ImageVector? = null
