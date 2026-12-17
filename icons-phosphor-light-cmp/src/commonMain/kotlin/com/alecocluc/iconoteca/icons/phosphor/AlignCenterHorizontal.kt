package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AlignCenterHorizontal: ImageVector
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
                moveTo(208f, 138f)
                horizontalLineTo(134f)
                verticalLineTo(118f)
                horizontalLineToRelative(50f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(64f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(134f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(50f)
                horizontalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 58f, 64f)
                verticalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(50f)
                verticalLineToRelative(20f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(74f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(206f)
                horizontalLineToRelative(74f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(152f)
                arcTo(14f, 14f, 0f, false, false, 208f, 138f)
                close()
                moveTo(70f, 104f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(184f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(72f)
                arcTo(2f, 2f, 0f, false, true, 70f, 104f)
                close()
                moveToRelative(140f, 88f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(152f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _AlignCenterHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterHorizontal: ImageVector? = null
