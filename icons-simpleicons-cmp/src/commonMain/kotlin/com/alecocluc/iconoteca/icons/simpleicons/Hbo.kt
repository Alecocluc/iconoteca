package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hbo: ImageVector
    get() {
        if (_Hbo != null) {
            return _Hbo!!
        }
        _Hbo = ImageVector.Builder(
            name = "Hbo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.042f, 16.896f)
                horizontalLineTo(4.414f)
                verticalLineToRelative(-3.754f)
                horizontalLineTo(2.708f)
                verticalLineToRelative(3.754f)
                horizontalLineTo(0.01f)
                lineTo(0f, 7.22f)
                horizontalLineToRelative(2.708f)
                verticalLineToRelative(3.6f)
                horizontalLineToRelative(1.706f)
                verticalLineToRelative(-3.6f)
                horizontalLineToRelative(2.628f)
                close()
                moveToRelative(12.043f, 0.046f)
                curveTo(21.795f, 16.94f, 24f, 14.689f, 24f, 11.978f)
                arcToRelative(4.89f, 4.89f, 0f, false, false, -4.915f, -4.92f)
                curveToRelative(-2.707f, -0.002f, -4.09f, 1.991f, -4.432f, 2.795f)
                curveToRelative(0.003f, -1.207f, -1.187f, -2.632f, -2.58f, -2.634f)
                horizontalLineTo(7.59f)
                verticalLineToRelative(9.674f)
                lineToRelative(4.181f, 0.001f)
                curveToRelative(1.686f, 0f, 2.886f, -1.46f, 2.888f, -2.713f)
                curveToRelative(0.385f, 0.788f, 1.72f, 2.762f, 4.427f, 2.76f)
                close()
                moveToRelative(-7.665f, -3.936f)
                curveToRelative(0.387f, 0f, 0.692f, 0.382f, 0.692f, 0.817f)
                curveToRelative(0f, 0.435f, -0.305f, 0.817f, -0.692f, 0.817f)
                horizontalLineToRelative(-1.33f)
                verticalLineToRelative(-1.634f)
                close()
                moveToRelative(0.005f, -3.633f)
                curveToRelative(0.387f, 0f, 0.692f, 0.382f, 0.692f, 0.817f)
                curveToRelative(0f, 0.436f, -0.305f, 0.818f, -0.692f, 0.818f)
                horizontalLineToRelative(-1.33f)
                verticalLineTo(9.373f)
                close()
                moveToRelative(1.77f, 2.607f)
                curveToRelative(0.305f, -0.039f, 0.813f, -0.387f, 0.992f, -0.61f)
                curveToRelative(-0.063f, 0.276f, -0.068f, 1.074f, 0.006f, 1.35f)
                curveToRelative(-0.204f, -0.314f, -0.688f, -0.701f, -0.998f, -0.74f)
                close()
                moveToRelative(3.43f, 0f)
                arcToRelative(2.462f, 2.462f, 0f, true, true, 4.924f, 0f)
                arcToRelative(2.462f, 2.462f, 0f, false, true, -4.925f, 0f)
                close()
                moveToRelative(2.462f, 1.936f)
                arcToRelative(1.936f, 1.936f, 0f, true, false, 0f, -3.872f)
                arcToRelative(1.936f, 1.936f, 0f, false, false, 0f, 3.872f)
                close()
            }
        }.build()
        return _Hbo!!
    }

@Suppress("ObjectPropertyName")
private var _Hbo: ImageVector? = null
