package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FaceMask: ImageVector
    get() {
        if (_FaceMask != null) {
            return _FaceMask!!
        }
        _FaceMask = ImageVector.Builder(
            name = "FaceMask",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174f, 104f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(80f)
                arcTo(6f, 6f, 0f, false, true, 174f, 104f)
                close()
                moveToRelative(-6f, 26f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(86f, -26f)
                verticalLineToRelative(24f)
                arcToRelative(30f, 30f, 0f, false, true, -30f, 30f)
                horizontalLineToRelative(-6.45f)
                curveToRelative(-6.2f, 14.54f, -18.81f, 27.31f, -37.35f, 37.61f)
                curveToRelative(-20.78f, 11.54f, -43f, 16.77f, -49.36f, 18.09f)
                arcToRelative(13.59f, 13.59f, 0f, false, true, -5.68f, 0f)
                curveToRelative(-6.33f, -1.32f, -28.58f, -6.55f, -49.36f, -18.09f)
                curveTo(57.26f, 185.31f, 44.65f, 172.54f, 38.45f, 158f)
                horizontalLineTo(32f)
                arcTo(30f, 30f, 0f, false, true, 2f, 128f)
                verticalLineTo(104f)
                arcTo(30f, 30f, 0f, false, true, 32f, 74f)
                horizontalLineToRelative(2.35f)
                arcToRelative(14f, 14f, 0f, false, true, 8.87f, -10.07f)
                lineToRelative(80f, -29.09f)
                arcToRelative(14f, 14f, 0f, false, true, 9.56f, 0f)
                lineToRelative(80f, 29.09f)
                arcTo(14f, 14f, 0f, false, true, 221.65f, 74f)
                horizontalLineTo(224f)
                arcTo(30f, 30f, 0f, false, true, 254f, 104f)
                close()
                moveTo(34.87f, 146f)
                arcToRelative(56.38f, 56.38f, 0f, false, true, -0.87f, -9.85f)
                verticalLineTo(86f)
                horizontalLineTo(32f)
                arcToRelative(18f, 18f, 0f, false, false, -18f, 18f)
                verticalLineToRelative(24f)
                arcToRelative(18f, 18f, 0f, false, false, 18f, 18f)
                close()
                moveTo(210f, 136.15f)
                verticalLineTo(77.09f)
                arcToRelative(2f, 2f, 0f, false, false, -1.32f, -1.88f)
                lineToRelative(-80f, -29.09f)
                arcToRelative(2f, 2f, 0f, false, false, -1.36f, 0f)
                lineToRelative(-80f, 29.09f)
                arcTo(2f, 2f, 0f, false, false, 46f, 77.09f)
                verticalLineToRelative(59.06f)
                arcToRelative(43.14f, 43.14f, 0f, false, false, 2.32f, 14.06f)
                horizontalLineToRelative(0f)
                curveToRelative(12.52f, 36.65f, 71.83f, 50.17f, 79.3f, 51.74f)
                arcToRelative(1.94f, 1.94f, 0f, false, false, 0.76f, 0f)
                curveTo(136.73f, 200.21f, 210f, 183.49f, 210f, 136.15f)
                close()
                moveTo(242f, 104f)
                arcToRelative(18f, 18f, 0f, false, false, -18f, -18f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(50.15f)
                arcToRelative(56.38f, 56.38f, 0f, false, true, -0.87f, 9.85f)
                horizontalLineTo(224f)
                arcToRelative(18f, 18f, 0f, false, false, 18f, -18f)
                close()
            }
        }.build()
        return _FaceMask!!
    }

@Suppress("ObjectPropertyName")
private var _FaceMask: ImageVector? = null
