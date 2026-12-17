package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Avira: ImageVector
    get() {
        if (_Avira != null) {
            return _Avira!!
        }
        _Avira = ImageVector.Builder(
            name = "Avira",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 23.414f)
                arcToRelative(0.586f, 0.586f, 0f, false, true, -0.586f, 0.587f)
                horizontalLineTo(0.585f)
                arcTo(0.586f, 0.586f, 0f, false, true, 0f, 23.414f)
                verticalLineTo(0.586f)
                curveToRelative(0f, -0.324f, 0.262f, -0.587f, 0.585f, -0.587f)
                horizontalLineToRelative(22.829f)
                curveToRelative(0.325f, 0f, 0.586f, 0.263f, 0.586f, 0.587f)
                verticalLineToRelative(22.828f)
                close()
                moveToRelative(-4.971f, -9.675f)
                lineToRelative(-0.04f, -0.044f)
                lineToRelative(-1.323f, 1.256f)
                arcToRelative(0.925f, 0.925f, 0f, false, true, -1.342f, 1.272f)
                arcToRelative(1.234f, 1.234f, 0f, false, true, -0.118f, -0.122f)
                lineToRelative(-3.56f, -3.753f)
                lineToRelative(4.857f, -4.609f)
                curveToRelative(-3.034f, -2.858f, -7.795f, -2.984f, -10.765f, -0.111f)
                curveToRelative(-2.969f, 2.874f, -3.337f, 7.527f, -0.539f, 10.838f)
                lineToRelative(5.106f, -4.845f)
                lineToRelative(3.748f, 3.952f)
                arcToRelative(2.777f, 2.777f, 0f, false, false, 1.995f, 0.74f)
                arcToRelative(2.681f, 2.681f, 0f, false, false, 1.772f, -0.742f)
                curveToRelative(0.559f, -0.526f, 0.894f, -1.272f, 0.887f, -2.022f)
                arcToRelative(2.702f, 2.702f, 0f, false, false, -0.678f, -1.81f)
                close()
                moveToRelative(-4.573f, -5.55f)
                lineToRelative(-7.65f, 7.259f)
                curveToRelative(-2.576f, -4.553f, 2.815f, -10.009f, 7.65f, -7.259f)
                close()
            }
        }.build()
        return _Avira!!
    }

@Suppress("ObjectPropertyName")
private var _Avira: ImageVector? = null
