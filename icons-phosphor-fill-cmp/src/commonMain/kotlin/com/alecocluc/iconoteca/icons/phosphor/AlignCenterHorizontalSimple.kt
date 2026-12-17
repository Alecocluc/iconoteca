package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AlignCenterHorizontalSimple: ImageVector
    get() {
        if (_AlignCenterHorizontalSimple != null) {
            return _AlignCenterHorizontalSimple!!
        }
        _AlignCenterHorizontalSimple = ImageVector.Builder(
            name = "AlignCenterHorizontalSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(136f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(176f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(96f)
                arcTo(16f, 16f, 0f, false, true, 48f, 80f)
                horizontalLineToRelative(72f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(80f)
                horizontalLineToRelative(72f)
                arcTo(16f, 16f, 0f, false, true, 224f, 96f)
                close()
            }
        }.build()
        return _AlignCenterHorizontalSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterHorizontalSimple: ImageVector? = null
