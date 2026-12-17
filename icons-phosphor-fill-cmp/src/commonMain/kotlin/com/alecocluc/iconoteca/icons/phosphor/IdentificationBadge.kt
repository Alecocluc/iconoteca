package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.IdentificationBadge: ImageVector
    get() {
        if (_IdentificationBadge != null) {
            return _IdentificationBadge!!
        }
        _IdentificationBadge = ImageVector.Builder(
            name = "IdentificationBadge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 200f, 24f)
                close()
                moveTo(96f, 48f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(84.81f, 150.4f)
                arcToRelative(8f, 8f, 0f, false, true, -11.21f, -1.6f)
                arcToRelative(52f, 52f, 0f, false, false, -83.2f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -12.8f, -9.6f)
                arcTo(67.88f, 67.88f, 0f, false, true, 101f, 165.51f)
                arcToRelative(40f, 40f, 0f, true, true, 53.94f, 0f)
                arcTo(67.88f, 67.88f, 0f, false, true, 182.4f, 187.2f)
                arcTo(8f, 8f, 0f, false, true, 180.81f, 198.4f)
                close()
                moveTo(152f, 136f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 152f, 136f)
                close()
            }
        }.build()
        return _IdentificationBadge!!
    }

@Suppress("ObjectPropertyName")
private var _IdentificationBadge: ImageVector? = null
