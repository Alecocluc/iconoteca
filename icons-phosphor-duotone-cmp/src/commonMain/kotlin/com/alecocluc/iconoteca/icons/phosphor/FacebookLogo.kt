package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FacebookLogo: ImageVector
    get() {
        if (_FacebookLogo != null) {
            return _FacebookLogo!!
        }
        _FacebookLogo = ImageVector.Builder(
            name = "FacebookLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(8f, 191.63f)
                verticalLineTo(152f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(112f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(152f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, 32f)
                verticalLineToRelative(24f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(63.63f)
                arcToRelative(88f, 88f, 0f, true, true, 16f, 0f)
                close()
            }
        }.build()
        return _FacebookLogo!!
    }

@Suppress("ObjectPropertyName")
private var _FacebookLogo: ImageVector? = null
