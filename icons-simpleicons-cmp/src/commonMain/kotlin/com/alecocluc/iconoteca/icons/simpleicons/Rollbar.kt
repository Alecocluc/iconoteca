package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rollbar: ImageVector
    get() {
        if (_Rollbar != null) {
            return _Rollbar!!
        }
        _Rollbar = ImageVector.Builder(
            name = "Rollbar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 2.5795f)
                curveToRelative(-0.0019f, -0.1956f, -0.1152f, -0.5064f, -0.484f, -0.584f)
                curveToRelative(-0.0578f, -0.0162f, -0.1178f, -0.0113f, -0.177f, -0.0104f)
                curveToRelative(-0.3082f, 0.0276f, -4.3793f, 0.4162f, -8.9551f, 2.4569f)
                curveToRelative(-2.7478f, 1.2221f, -4.8747f, 3.0984f, -6.213f, 5.376f)
                lineToRelative(-0.3449f, 0.1494f)
                curveTo(2.9271f, 12.1542f, 0f, 16.4046f, 0f, 21.338f)
                verticalLineToRelative(0.0828f)
                curveToRelative(0f, 0.3392f, 0.2786f, 0.5955f, 0.5967f, 0.5955f)
                horizontalLineToRelative(16.2625f)
                curveToRelative(0.1045f, 0f, 0.2506f, -0.0351f, 0.3748f, -0.1391f)
                lineToRelative(6.5533f, -5.5255f)
                arcToRelative(0.5932f, 0.5932f, 0f, false, false, 0.2116f, -0.4598f)
                verticalLineTo(2.5795f)
                close()
                moveToRelative(-6.5544f, 17.5582f)
                verticalLineTo(8.382f)
                lineToRelative(5.3622f, -4.5195f)
                verticalLineToRelative(11.7557f)
                close()
                moveTo(7.3684f, 16.4908f)
                horizontalLineToRelative(8.885f)
                verticalLineToRelative(4.3333f)
                horizontalLineTo(2.227f)
                close()
                moveTo(14.868f, 5.532f)
                arcToRelative(30.7234f, 30.7234f, 0f, false, true, 6.5315f, -2.043f)
                lineTo(16.6063f, 7.53f)
                arcToRelative(30.4061f, 30.4061f, 0f, false, false, -6.489f, 1.528f)
                curveToRelative(1.1866f, -1.4487f, 2.787f, -2.6501f, 4.7506f, -3.5262f)
                close()
                moveTo(8.978f, 10.7722f)
                arcToRelative(30.7706f, 30.7706f, 0f, false, true, 7.2753f, -1.9947f)
                verticalLineToRelative(6.5211f)
                horizontalLineToRelative(-8.494f)
                arcToRelative(10.5382f, 10.5382f, 0f, false, true, 1.2187f, -4.5264f)
                close()
                moveToRelative(-1.636f, 0.7611f)
                arcToRelative(11.8074f, 11.8074f, 0f, false, false, -0.7887f, 4.0826f)
                lineToRelative(-5.2886f, 4.4632f)
                curveToRelative(0.4f, -3.6262f, 2.5535f, -6.6591f, 6.0773f, -8.5458f)
                close()
            }
        }.build()
        return _Rollbar!!
    }

@Suppress("ObjectPropertyName")
private var _Rollbar: ImageVector? = null
