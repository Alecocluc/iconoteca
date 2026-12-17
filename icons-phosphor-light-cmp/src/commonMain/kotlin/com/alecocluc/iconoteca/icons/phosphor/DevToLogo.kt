package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DevToLogo: ImageVector
    get() {
        if (_DevToLogo != null) {
            return _DevToLogo!!
        }
        _DevToLogo = ImageVector.Builder(
            name = "DevToLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 58f)
                horizontalLineTo(24f)
                arcTo(14f, 14f, 0f, false, false, 10f, 72f)
                verticalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(232f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 232f, 58f)
                close()
                moveToRelative(2f, 126f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(24f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(232f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(126f, 102f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(126f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
                moveToRelative(87.78f, -4.38f)
                lineToRelative(-18f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, -11.56f, 0f)
                lineToRelative(-18f, -64f)
                arcToRelative(6f, 6f, 0f, false, true, 11.56f, -3.24f)
                lineTo(190f, 137.84f)
                lineToRelative(12.22f, -43.46f)
                arcToRelative(6f, 6f, 0f, true, true, 11.56f, 3.24f)
                close()
                moveTo(64f, 90f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(8f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, -30f)
                verticalLineTo(120f)
                arcTo(30f, 30f, 0f, false, false, 64f, 90f)
                close()
                moveToRelative(18f, 46f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, 18f)
                horizontalLineTo(62f)
                verticalLineTo(102f)
                horizontalLineToRelative(2f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                close()
            }
        }.build()
        return _DevToLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DevToLogo: ImageVector? = null
