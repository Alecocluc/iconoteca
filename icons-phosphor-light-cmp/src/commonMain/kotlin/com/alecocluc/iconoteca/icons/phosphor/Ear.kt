package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Ear: ImageVector
    get() {
        if (_Ear != null) {
            return _Ear!!
        }
        _Ear = ImageVector.Builder(
            name = "Ear",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214f, 104f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcToRelative(74f, 74f, 0f, false, false, -148f, 0f)
                curveToRelative(0f, 27.55f, 8.83f, 36.06f, 18.18f, 45.08f)
                curveToRelative(4.31f, 4.15f, 8.77f, 8.45f, 12.16f, 14.47f)
                curveTo(88.15f, 170.31f, 90f, 178.3f, 90f, 188f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, 38f)
                curveToRelative(10.74f, 0f, 19.69f, -4.52f, 27.37f, -13.82f)
                arcToRelative(6f, 6f, 0f, false, true, 9.26f, 7.64f)
                curveTo(154.66f, 231.88f, 142.34f, 238f, 128f, 238f)
                arcToRelative(50.06f, 50.06f, 0f, false, true, -50f, -50f)
                curveToRelative(0f, -16.64f, -6.24f, -22.66f, -14.15f, -30.29f)
                curveTo(54.12f, 148.33f, 42f, 136.64f, 42f, 104f)
                arcToRelative(86f, 86f, 0f, false, true, 172f, 0f)
                close()
                moveToRelative(-37.14f, 58.81f)
                arcToRelative(6f, 6f, 0f, false, false, -8.19f, 2.19f)
                arcTo(10f, 10f, 0f, false, true, 150f, 160f)
                curveToRelative(0f, -10f, 5f, -16.67f, 10.8f, -24.4f)
                curveTo(167f, 127.35f, 174f, 118f, 174f, 104f)
                arcToRelative(46f, 46f, 0f, false, false, -92f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(34f, 34f, 0f, false, true, 68f, 0f)
                curveToRelative(0f, 10f, -5f, 16.67f, -10.8f, 24.4f)
                curveTo(145f, 136.65f, 138f, 146f, 138f, 160f)
                arcToRelative(22f, 22f, 0f, false, false, 41.05f, 11f)
                arcTo(6f, 6f, 0f, false, false, 176.86f, 162.81f)
                close()
            }
        }.build()
        return _Ear!!
    }

@Suppress("ObjectPropertyName")
private var _Ear: ImageVector? = null
