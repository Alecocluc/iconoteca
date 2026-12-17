package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AlignCenterVerticalSimple: ImageVector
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
                moveTo(208f, 122f)
                horizontalLineTo(174f)
                verticalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(96f)
                arcTo(14f, 14f, 0f, false, false, 82f, 48f)
                verticalLineToRelative(74f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(82f)
                verticalLineToRelative(74f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(134f)
                horizontalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-46f, 86f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _AlignCenterVerticalSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterVerticalSimple: ImageVector? = null
