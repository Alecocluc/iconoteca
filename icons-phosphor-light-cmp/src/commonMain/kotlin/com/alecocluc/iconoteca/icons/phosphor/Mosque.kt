package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Mosque: ImageVector
    get() {
        if (_Mosque != null) {
            return _Mosque!!
        }
        _Mosque = ImageVector.Builder(
            name = "Mosque",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 130f)
                arcToRelative(21.84f, 21.84f, 0f, false, false, -10f, 2.41f)
                verticalLineTo(128f)
                curveToRelative(0f, -40.71f, -29.31f, -60.22f, -52.87f, -75.9f)
                curveTo(146.57f, 42.41f, 134f, 34f, 134f, 24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                curveToRelative(0f, 10f, -12.57f, 18.41f, -27.13f, 28.1f)
                curveTo(71.31f, 67.78f, 42f, 87.29f, 42f, 128f)
                verticalLineToRelative(4.41f)
                arcTo(22f, 22f, 0f, false, false, 10f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(176f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(176f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(152f)
                arcTo(22f, 22f, 0f, false, false, 224f, 130f)
                close()
                moveTo(101.52f, 62.09f)
                curveToRelative(10.37f, -6.9f, 20.38f, -13.56f, 26.48f, -21.57f)
                curveToRelative(6.1f, 8f, 16.11f, 14.67f, 26.48f, 21.57f)
                curveTo(175.41f, 76f, 199f, 91.71f, 201.73f, 122f)
                horizontalLineTo(54.27f)
                curveTo(57f, 91.71f, 80.59f, 76f, 101.52f, 62.09f)
                close()
                moveTo(22f, 152f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                verticalLineToRelative(50f)
                horizontalLineTo(22f)
                close()
                moveToRelative(138f, 2f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, 22f)
                verticalLineToRelative(26f)
                horizontalLineTo(118f)
                verticalLineTo(176f)
                arcToRelative(22f, 22f, 0f, false, false, -44f, 0f)
                verticalLineToRelative(26f)
                horizontalLineTo(54f)
                verticalLineTo(134f)
                horizontalLineTo(202f)
                verticalLineToRelative(68f)
                horizontalLineTo(182f)
                verticalLineTo(176f)
                arcTo(22f, 22f, 0f, false, false, 160f, 154f)
                close()
                moveToRelative(74f, 48f)
                horizontalLineTo(214f)
                verticalLineTo(152f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                close()
            }
        }.build()
        return _Mosque!!
    }

@Suppress("ObjectPropertyName")
private var _Mosque: ImageVector? = null
