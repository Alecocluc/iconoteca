package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MegaphoneSimple: ImageVector
    get() {
        if (_MegaphoneSimple != null) {
            return _MegaphoneSimple!!
        }
        _MegaphoneSimple = ImageVector.Builder(
            name = "MegaphoneSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.7f, 82.83f)
                lineToRelative(-176.1f, -54f)
                arcTo(20f, 20f, 0f, false, false, 20f, 48f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 19.94f, 20f)
                arcToRelative(20.38f, 20.38f, 0f, false, false, 5.66f, -0.81f)
                lineTo(124f, 187.14f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(32f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(165.05f)
                lineToRelative(25.7f, -7.88f)
                arcTo(20.12f, 20.12f, 0f, false, false, 236f, 138f)
                verticalLineTo(102f)
                arcTo(20.12f, 20.12f, 0f, false, false, 221.7f, 82.83f)
                close()
                moveTo(124f, 162f)
                lineTo(44f, 186.58f)
                verticalLineTo(53.42f)
                lineTo(124f, 78f)
                close()
                moveToRelative(48f, 26f)
                horizontalLineTo(148f)
                verticalLineToRelative(-8.22f)
                lineToRelative(24f, -7.36f)
                close()
                moveToRelative(40f, -53f)
                lineToRelative(-64f, 19.63f)
                verticalLineTo(85.33f)
                lineTo(212f, 105f)
                close()
            }
        }.build()
        return _MegaphoneSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneSimple: ImageVector? = null
