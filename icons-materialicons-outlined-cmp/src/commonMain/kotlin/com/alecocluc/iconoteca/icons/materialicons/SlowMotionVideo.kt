package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SlowMotionVideo: ImageVector
    get() {
        if (_SlowMotionVideo != null) {
            return _SlowMotionVideo!!
        }
        _SlowMotionVideo = ImageVector.Builder(
            name = "SlowMotionVideo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.05f, 9.79f)
                lineTo(10f, 7.5f)
                verticalLineToRelative(9f)
                lineToRelative(3.05f, -2.29f)
                lineTo(16f, 12f)
                lineToRelative(-2.95f, -2.21f)
                close()
                moveToRelative(0f, 0f)
                lineTo(10f, 7.5f)
                verticalLineToRelative(9f)
                lineToRelative(3.05f, -2.29f)
                lineTo(16f, 12f)
                lineToRelative(-2.95f, -2.21f)
                close()
                moveToRelative(0f, 0f)
                lineTo(10f, 7.5f)
                verticalLineToRelative(9f)
                lineToRelative(3.05f, -2.29f)
                lineTo(16f, 12f)
                lineToRelative(-2.95f, -2.21f)
                close()
                moveTo(11f, 4.07f)
                verticalLineTo(2.05f)
                curveToRelative(-2.01f, 0.2f, -3.84f, 1f, -5.32f, 2.21f)
                lineTo(7.1f, 5.69f)
                arcTo(7.941f, 7.941f, 0f, false, true, 11f, 4.07f)
                close()
                moveTo(5.69f, 7.1f)
                lineTo(4.26f, 5.68f)
                arcTo(9.949f, 9.949f, 0f, false, false, 2.05f, 11f)
                horizontalLineToRelative(2.02f)
                curveToRelative(0.18f, -1.46f, 0.76f, -2.79f, 1.62f, -3.9f)
                close()
                moveTo(4.07f, 13f)
                horizontalLineTo(2.05f)
                curveToRelative(0.2f, 2.01f, 1f, 3.84f, 2.21f, 5.32f)
                lineToRelative(1.43f, -1.43f)
                arcTo(7.868f, 7.868f, 0f, false, true, 4.07f, 13f)
                close()
                moveToRelative(1.61f, 6.74f)
                arcTo(9.981f, 9.981f, 0f, false, false, 11f, 21.95f)
                verticalLineToRelative(-2.02f)
                arcToRelative(7.941f, 7.941f, 0f, false, true, -3.9f, -1.62f)
                lineToRelative(-1.42f, 1.43f)
                close()
                moveTo(22f, 12f)
                curveToRelative(0f, 5.16f, -3.92f, 9.42f, -8.95f, 9.95f)
                verticalLineToRelative(-2.02f)
                curveTo(16.97f, 19.41f, 20f, 16.05f, 20f, 12f)
                reflectiveCurveToRelative(-3.03f, -7.41f, -6.95f, -7.93f)
                verticalLineTo(2.05f)
                curveTo(18.08f, 2.58f, 22f, 6.84f, 22f, 12f)
                close()
            }
        }.build()
        return _SlowMotionVideo!!
    }

@Suppress("ObjectPropertyName")
private var _SlowMotionVideo: ImageVector? = null
