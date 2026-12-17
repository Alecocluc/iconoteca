package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Hand: ImageVector
    get() {
        if (_Hand != null) {
            return _Hand!!
        }
        _Hand = ImageVector.Builder(
            name = "Hand",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 52f)
                arcToRelative(23.9f, 23.9f, 0f, false, false, -16f, 6.13f)
                verticalLineTo(44f)
                arcToRelative(24f, 24f, 0f, false, false, -47.93f, -1.8f)
                arcTo(24f, 24f, 0f, false, false, 84f, 60f)
                verticalLineToRelative(78f)
                lineTo(72.75f, 119.94f)
                arcToRelative(24f, 24f, 0f, false, false, -41.62f, 23.92f)
                curveTo(64.44f, 214.12f, 82.17f, 236f, 128f, 236f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, 84f, -84f)
                verticalLineTo(76f)
                arcTo(24f, 24f, 0f, false, false, 188f, 52f)
                close()
                moveToRelative(16f, 100f)
                arcToRelative(76.09f, 76.09f, 0f, false, true, -76f, 76f)
                curveToRelative(-37.29f, 0f, -53.59f, -11.51f, -89.71f, -87.71f)
                lineToRelative(-0.15f, -0.29f)
                arcToRelative(16f, 16f, 0f, false, true, 27.71f, -16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.07f, 0.12f)
                lineToRelative(18.68f, 30f)
                arcTo(4f, 4f, 0f, false, false, 92f, 152f)
                verticalLineTo(60f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(44f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(76f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(76f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                close()
            }
        }.build()
        return _Hand!!
    }

@Suppress("ObjectPropertyName")
private var _Hand: ImageVector? = null
