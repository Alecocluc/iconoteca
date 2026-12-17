package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bus: ImageVector
    get() {
        if (_Bus != null) {
            return _Bus!!
        }
        _Bus = ImageVector.Builder(
            name = "Bus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 34f)
                horizontalLineTo(72f)
                arcTo(30f, 30f, 0f, false, false, 42f, 64f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(80f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(190f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(18f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(64f)
                arcTo(30f, 30f, 0f, false, false, 184f, 34f)
                close()
                moveTo(54f, 178f)
                verticalLineTo(118f)
                horizontalLineTo(202f)
                verticalLineToRelative(60f)
                close()
                moveTo(54f, 78f)
                horizontalLineTo(202f)
                verticalLineToRelative(28f)
                horizontalLineTo(54f)
                close()
                moveTo(72f, 46f)
                horizontalLineTo(184f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                verticalLineToRelative(2f)
                horizontalLineTo(54f)
                verticalLineTo(64f)
                arcTo(18f, 18f, 0f, false, true, 72f, 46f)
                close()
                moveTo(82f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(190f)
                horizontalLineTo(82f)
                close()
                moveToRelative(118f, 2f)
                horizontalLineTo(176f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(190f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(18f)
                arcTo(2f, 2f, 0f, false, true, 200f, 210f)
                close()
                moveToRelative(-98f, -62f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 102f, 148f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 174f, 148f)
                close()
                moveToRelative(72f, -68f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(22f, 80f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _Bus!!
    }

@Suppress("ObjectPropertyName")
private var _Bus: ImageVector? = null
