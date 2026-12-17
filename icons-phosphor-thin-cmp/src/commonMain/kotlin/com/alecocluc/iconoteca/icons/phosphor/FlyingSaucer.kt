package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FlyingSaucer: ImageVector
    get() {
        if (_FlyingSaucer != null) {
            return _FlyingSaucer!!
        }
        _FlyingSaucer = ImageVector.Builder(
            name = "FlyingSaucer",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(179.79f, 214.73f)
                arcToRelative(4f, 4f, 0f, false, true, -2.53f, 5.06f)
                arcTo(3.92f, 3.92f, 0f, false, true, 176f, 220f)
                arcToRelative(4f, 4f, 0f, false, true, -3.79f, -2.73f)
                lineToRelative(-8f, -24f)
                arcToRelative(4f, 4f, 0f, true, true, 7.58f, -2.54f)
                close()
                moveTo(128f, 188f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(192f)
                arcTo(4f, 4f, 0f, false, false, 128f, 188f)
                close()
                moveToRelative(-38.74f, 0.2f)
                arcToRelative(4f, 4f, 0f, false, false, -5.05f, 2.53f)
                lineToRelative(-8f, 24f)
                arcToRelative(4f, 4f, 0f, true, false, 7.58f, 2.54f)
                lineToRelative(8f, -24f)
                arcTo(4f, 4f, 0f, false, false, 89.26f, 188.2f)
                close()
                moveTo(244f, 112f)
                curveToRelative(0f, 29.16f, -50.95f, 52f, -116f, 52f)
                reflectiveCurveTo(12f, 141.16f, 12f, 112f)
                curveToRelative(0f, -20.31f, 24.8f, -38.16f, 64.84f, -46.8f)
                arcToRelative(59.65f, 59.65f, 0f, false, true, 93.31f, -11.9f)
                arcToRelative(60.91f, 60.91f, 0f, false, true, 9.42f, 12f)
                curveTo(219.36f, 74f, 244f, 91.77f, 244f, 112f)
                close()
                moveTo(76f, 96.83f)
                verticalLineToRelative(3f)
                arcToRelative(11.9f, 11.9f, 0f, false, false, 9.24f, 11.64f)
                arcTo(192f, 192f, 0f, false, false, 128f, 116f)
                arcToRelative(192f, 192f, 0f, false, false, 42.75f, -4.48f)
                arcTo(11.9f, 11.9f, 0f, false, false, 180f, 99.88f)
                verticalLineTo(96f)
                arcToRelative(52f, 52f, 0f, false, false, -52.69f, -52f)
                curveTo(99f, 44.37f, 76f, 68.07f, 76f, 96.83f)
                close()
                moveTo(236f, 112f)
                curveToRelative(0f, -15f, -20.13f, -29.37f, -51.94f, -37.43f)
                arcTo(59.9f, 59.9f, 0f, false, true, 188f, 96f)
                verticalLineToRelative(3.91f)
                arcToRelative(19.87f, 19.87f, 0f, false, true, -15.45f, 19.41f)
                arcTo(199.69f, 199.69f, 0f, false, true, 128f, 124f)
                arcToRelative(199.69f, 199.69f, 0f, false, true, -44.54f, -4.68f)
                arcTo(19.86f, 19.86f, 0f, false, true, 68f, 99.91f)
                horizontalLineToRelative(0f)
                verticalLineTo(96.85f)
                arcToRelative(60.91f, 60.91f, 0f, false, true, 4.25f, -22.36f)
                curveTo(40.25f, 82.54f, 20f, 96.88f, 20f, 112f)
                curveToRelative(0f, 23.85f, 49.46f, 44f, 108f, 44f)
                reflectiveCurveTo(236f, 135.85f, 236f, 112f)
                close()
            }
        }.build()
        return _FlyingSaucer!!
    }

@Suppress("ObjectPropertyName")
private var _FlyingSaucer: ImageVector? = null
