package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Opencontainersinitiative: ImageVector
    get() {
        if (_Opencontainersinitiative != null) {
            return _Opencontainersinitiative!!
        }
        _Opencontainersinitiative = ImageVector.Builder(
            name = "Opencontainersinitiative",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                close()
                moveToRelative(20.547f, 20.431f)
                horizontalLineTo(3.448f)
                verticalLineTo(3.573f)
                horizontalLineToRelative(17.104f)
                verticalLineTo(20.43f)
                close()
                moveToRelative(-5.155f, -9.979f)
                horizontalLineToRelative(3.436f)
                verticalLineToRelative(8.255f)
                horizontalLineToRelative(-3.436f)
                close()
                moveToRelative(0f, -5.16f)
                horizontalLineToRelative(3.436f)
                verticalLineToRelative(3.436f)
                horizontalLineToRelative(-3.436f)
                close()
                moveToRelative(-6.789f, 9.976f)
                verticalLineTo(8.732f)
                horizontalLineToRelative(5.074f)
                verticalLineToRelative(-3.44f)
                horizontalLineTo(5.164f)
                verticalLineToRelative(13.415f)
                horizontalLineToRelative(8.513f)
                verticalLineToRelative(-3.44f)
                close()
            }
        }.build()
        return _Opencontainersinitiative!!
    }

@Suppress("ObjectPropertyName")
private var _Opencontainersinitiative: ImageVector? = null
