package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AlignCenterHorizontal: ImageVector
    get() {
        if (_AlignCenterHorizontal != null) {
            return _AlignCenterHorizontal!!
        }
        _AlignCenterHorizontal = ImageVector.Builder(
            name = "AlignCenterHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 136f)
                horizontalLineTo(140f)
                verticalLineTo(120f)
                horizontalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(60f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(140f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 52f, 60f)
                verticalLineToRelative(40f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(16f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(40f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(68f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(156f)
                arcTo(20f, 20f, 0f, false, false, 208f, 136f)
                close()
                moveTo(76f, 64f)
                horizontalLineTo(180f)
                verticalLineTo(96f)
                horizontalLineTo(76f)
                close()
                moveTo(204f, 192f)
                horizontalLineTo(52f)
                verticalLineTo(160f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _AlignCenterHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterHorizontal: ImageVector? = null
