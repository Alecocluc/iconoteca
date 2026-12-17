package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.AlignBottom: ImageVector
    get() {
        if (_AlignBottom != null) {
            return _AlignBottom!!
        }
        _AlignBottom = ImageVector.Builder(
            name = "AlignBottom",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 216f)
                close()
                moveToRelative(-88f, -40f)
                verticalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(152f)
                arcTo(16f, 16f, 0f, false, true, 136f, 176f)
                close()
                moveToRelative(16f, 0f)
                horizontalLineToRelative(40f)
                verticalLineTo(80f)
                horizontalLineTo(152f)
                close()
                moveTo(48f, 176f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 64f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 48f, 176f)
                close()
                moveToRelative(16f, 0f)
                horizontalLineToRelative(40f)
                verticalLineTo(40f)
                horizontalLineTo(64f)
                close()
            }
        }.build()
        return _AlignBottom!!
    }

@Suppress("ObjectPropertyName")
private var _AlignBottom: ImageVector? = null
