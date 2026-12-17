package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Namecheap: ImageVector
    get() {
        if (_Namecheap != null) {
            return _Namecheap!!
        }
        _Namecheap = ImageVector.Builder(
            name = "Namecheap",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.295f, 17.484f)
                curveToRelative(0.227f, 0.403f, 0.57f, 0.728f, 0.985f, 0.931f)
                curveToRelative(-0.309f, 0.15f, -0.647f, 0.229f, -0.99f, 0.232f)
                horizontalLineToRelative(-3.068f)
                arcToRelative(2.26f, 2.26f, 0f, false, true, -1.957f, -1.143f)
                lineTo(6.705f, 6.511f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, -0.974f, -0.922f)
                curveToRelative(0.309f, -0.153f, 0.652f, -0.233f, 0.997f, -0.232f)
                horizontalLineToRelative(3.05f)
                curveToRelative(0.81f, 0.003f, 1.558f, 0.438f, 1.959f, 1.143f)
                lineToRelative(5.558f, 10.984f)
                close()
                moveToRelative(-9.329f, -7.392f)
                lineTo(6.269f, 6.755f)
                curveToRelative(-0.209f, -0.392f, -0.582f, -0.657f, -0.984f, -0.829f)
                curveToRelative(-0.204f, 0.165f, -0.391f, 0.35f, -0.522f, 0.581f)
                curveToRelative(-0.184f, 0.349f, -4.391f, 8.648f, -4.569f, 8.987f)
                arcToRelative(2.245f, 2.245f, 0f, false, false, 4.016f, 1.999f)
                lineToRelative(3.756f, -7.401f)
                close()
                moveToRelative(15.846f, -1.593f)
                arcToRelative(2.245f, 2.245f, 0f, false, false, -1.162f, -2.955f)
                verticalLineToRelative(-0.001f)
                arcToRelative(2.243f, 2.243f, 0f, false, false, -0.892f, -0.187f)
                lineToRelative(-0.003f, -0.011f)
                curveToRelative(-0.816f, 0f, -1.569f, 0.443f, -1.965f, 1.157f)
                lineToRelative(-3.749f, 7.414f)
                lineToRelative(1.689f, 3.323f)
                curveToRelative(0.213f, 0.399f, 0.59f, 0.664f, 0.998f, 0.839f)
                curveToRelative(0.252f, -0.2f, 0.473f, -0.444f, 0.605f, -0.742f)
                lineToRelative(4.479f, -8.837f)
                close()
            }
        }.build()
        return _Namecheap!!
    }

@Suppress("ObjectPropertyName")
private var _Namecheap: ImageVector? = null
