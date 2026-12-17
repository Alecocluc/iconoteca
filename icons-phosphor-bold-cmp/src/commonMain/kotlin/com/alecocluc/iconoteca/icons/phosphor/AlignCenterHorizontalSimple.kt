package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AlignCenterHorizontalSimple: ImageVector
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
                moveTo(208f, 76f)
                horizontalLineTo(140f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(76f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(180f)
                horizontalLineToRelative(68f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(96f)
                arcTo(20f, 20f, 0f, false, false, 208f, 76f)
                close()
                moveToRelative(-4f, 80f)
                horizontalLineTo(52f)
                verticalLineTo(100f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _AlignCenterHorizontalSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterHorizontalSimple: ImageVector? = null
