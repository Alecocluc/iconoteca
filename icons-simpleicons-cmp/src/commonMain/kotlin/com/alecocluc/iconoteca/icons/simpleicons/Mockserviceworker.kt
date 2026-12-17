package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mockserviceworker: ImageVector
    get() {
        if (_Mockserviceworker != null) {
            return _Mockserviceworker!!
        }
        _Mockserviceworker = ImageVector.Builder(
            name = "Mockserviceworker",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 0f)
                arcTo(4.49f, 4.49f, 0f, false, false, 0f, 4.5f)
                verticalLineToRelative(15f)
                arcTo(4.49f, 4.49f, 0f, false, false, 4.5f, 24f)
                horizontalLineToRelative(15f)
                arcToRelative(4.49f, 4.49f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-15f)
                arcTo(4.49f, 4.49f, 0f, false, false, 19.5f, 0f)
                close()
                moveToRelative(1.633f, 4.43f)
                lineToRelative(11.715f, 0.013f)
                curveToRelative(0.623f, 0.001f, 1.208f, 0.26f, 1.62f, 0.674f)
                curveToRelative(0.414f, 0.414f, 0.671f, 1f, 0.67f, 1.623f)
                verticalLineToRelative(0.086f)
                lineToRelative(-1.224f, 11.799f)
                arcToRelative(2.31f, 2.31f, 0f, false, true, -0.836f, 1.545f)
                arcToRelative(2.293f, 2.293f, 0f, false, true, -3.15f, -0.246f)
                lineTo(4.426f, 8.262f)
                arcToRelative(2.31f, 2.31f, 0f, false, true, -0.586f, -1.657f)
                arcTo(2.295f, 2.295f, 0f, false, true, 6.133f, 4.43f)
                close()
                moveToRelative(2.363f, 3.35f)
                lineToRelative(7.334f, 8.146f)
                lineToRelative(0.844f, -8.137f)
                close()
                moveToRelative(1.123f, 0.501f)
                lineToRelative(3.244f, 0.004f)
                lineToRelative(2.92f, 3.244f)
                lineToRelative(-0.336f, 3.227f)
                close()
                moveTo(4.678f, 9.287f)
                lineToRelative(3.017f, 3.354f)
                lineToRelative(-0.369f, 3.57f)
                lineToRelative(3.588f, 0.004f)
                lineToRelative(3.018f, 3.351f)
                lineToRelative(-7.78f, -0.01f)
                curveToRelative(-0.623f, 0f, -1.208f, -0.26f, -1.62f, -0.673f)
                curveToRelative(-0.414f, -0.414f, -0.671f, -1f, -0.67f, -1.623f)
                verticalLineToRelative(-0.086f)
                close()
            }
        }.build()
        return _Mockserviceworker!!
    }

@Suppress("ObjectPropertyName")
private var _Mockserviceworker: ImageVector? = null
