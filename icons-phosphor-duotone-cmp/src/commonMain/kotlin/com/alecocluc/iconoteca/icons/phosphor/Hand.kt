package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Hand: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 76f)
                verticalLineToRelative(76f)
                arcToRelative(80f, 80f, 0f, false, true, -80f, 80f)
                curveToRelative(-44.18f, 0f, -60.75f, -21.28f, -93.32f, -90f)
                arcToRelative(20f, 20f, 0f, false, true, 34.64f, -20f)
                lineTo(88f, 152f)
                verticalLineTo(60f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineTo(44f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineTo(76f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 48f)
                arcToRelative(27.75f, 27.75f, 0f, false, false, -12f, 2.71f)
                verticalLineTo(44f)
                arcToRelative(28f, 28f, 0f, false, false, -54.65f, -8.6f)
                arcTo(28f, 28f, 0f, false, false, 80f, 60f)
                verticalLineToRelative(64f)
                lineToRelative(-3.82f, -6.13f)
                arcToRelative(28f, 28f, 0f, false, false, -48.6f, 27.82f)
                curveToRelative(16f, 33.77f, 28.93f, 57.72f, 43.72f, 72.69f)
                curveTo(86.24f, 233.54f, 103.2f, 240f, 128f, 240f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, 88f, -88f)
                verticalLineTo(76f)
                arcTo(28f, 28f, 0f, false, false, 188f, 48f)
                close()
                moveToRelative(12f, 104f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, 72f)
                curveToRelative(-20.38f, 0f, -33.51f, -4.88f, -45.33f, -16.85f)
                curveTo(69.44f, 193.74f, 57.26f, 171f, 41.9f, 138.58f)
                arcToRelative(6.36f, 6.36f, 0f, false, false, -0.3f, -0.58f)
                arcToRelative(12f, 12f, 0f, false, true, 20.79f, -12f)
                arcToRelative(1.76f, 1.76f, 0f, false, false, 0.14f, 0.23f)
                lineToRelative(18.67f, 30f)
                arcTo(8f, 8f, 0f, false, false, 96f, 152f)
                verticalLineTo(60f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(60f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(44f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(76f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _Hand!!
    }

@Suppress("ObjectPropertyName")
private var _Hand: ImageVector? = null
