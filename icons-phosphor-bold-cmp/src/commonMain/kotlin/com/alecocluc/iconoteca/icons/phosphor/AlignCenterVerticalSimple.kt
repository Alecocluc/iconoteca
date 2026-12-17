package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AlignCenterVerticalSimple: ImageVector
    get() {
        if (_AlignCenterVerticalSimple != null) {
            return _AlignCenterVerticalSimple!!
        }
        _AlignCenterVerticalSimple = ImageVector.Builder(
            name = "AlignCenterVerticalSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 116f)
                horizontalLineTo(180f)
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(96f)
                arcTo(20f, 20f, 0f, false, false, 76f, 48f)
                verticalLineToRelative(68f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(76f)
                verticalLineToRelative(68f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(140f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-52f, 88f)
                horizontalLineTo(100f)
                verticalLineTo(52f)
                horizontalLineToRelative(56f)
                close()
            }
        }.build()
        return _AlignCenterVerticalSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterVerticalSimple: ImageVector? = null
