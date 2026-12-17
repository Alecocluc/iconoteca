package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Decentraland: ImageVector
    get() {
        if (_Decentraland != null) {
            return _Decentraland!!
        }
        _Decentraland = ImageVector.Builder(
            name = "Decentraland",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.9246f, 18.9776f)
                horizontalLineToRelative(3.1342f)
                lineToRelative(-3.1342f, -3.7778f)
                close()
                moveToRelative(-8.507f, -9.4221f)
                verticalLineToRelative(6.6221f)
                horizontalLineToRelative(5.5072f)
                close()
                moveTo(12.0442f, 0f)
                curveTo(5.4177f, 0f, 0f, 5.3333f, 0f, 11.9555f)
                curveToRelative(0f, 1.4666f, 0.2687f, 2.8888f, 0.7612f, 4.1777f)
                lineToRelative(4.6565f, -5.5555f)
                lineTo(8.104f, 7.3333f)
                lineToRelative(6.537f, 7.8221f)
                lineToRelative(1.8805f, -2.2666f)
                lineToRelative(4.9252f, 5.8666f)
                horizontalLineToRelative(0.403f)
                curveToRelative(1.388f, -1.9555f, 2.1491f, -4.311f, 2.1491f, -6.8444f)
                curveTo(24.0885f, 5.3333f, 18.6708f, 0f, 12.0442f, 0f)
                close()
                moveTo(8.0593f, 6.2666f)
                curveToRelative(-0.9402f, 0f, -1.6566f, -0.7555f, -1.6566f, -1.6444f)
                curveToRelative(0f, -0.8889f, 0.7612f, -1.6444f, 1.6566f, -1.6444f)
                curveToRelative(0.9403f, 0f, 1.6567f, 0.7555f, 1.6567f, 1.6444f)
                curveToRelative(0f, 0.8889f, -0.7164f, 1.6444f, -1.6567f, 1.6444f)
                close()
                moveToRelative(8.731f, 5.3777f)
                curveToRelative(-1.8358f, 0f, -3.3133f, -1.4666f, -3.3133f, -3.2888f)
                curveToRelative(0f, -1.8222f, 1.4775f, -3.2889f, 3.3133f, -3.2889f)
                curveToRelative(1.8357f, 0f, 3.3133f, 1.4667f, 3.3133f, 3.2889f)
                curveToRelative(0.0447f, 1.8222f, -1.4776f, 3.2888f, -3.3133f, 3.2888f)
                close()
                moveToRelative(-3.985f, 5.7334f)
                horizontalLineTo(1.1642f)
                curveToRelative(0.2686f, 0.5333f, 0.582f, 1.0222f, 0.8955f, 1.511f)
                horizontalLineToRelative(9.4473f)
                close()
                moveTo(4.4776f, 21.422f)
                horizontalLineToRelative(14.9993f)
                curveToRelative(0.4925f, -0.4f, 1.0298f, -0.8889f, 1.3432f, -1.2444f)
                horizontalLineTo(3.1343f)
                curveToRelative(0.4477f, 0.4444f, 0.8954f, 0.8889f, 1.3432f, 1.2444f)
                close()
                moveToRelative(7.5668f, 2.5777f)
                curveToRelative(1.97f, 0f, 3.8506f, -0.4444f, 5.5072f, -1.2889f)
                horizontalLineTo(6.5371f)
                curveTo(8.1937f, 23.5554f, 10.0295f, 24f, 12.0443f, 24f)
                close()
            }
        }.build()
        return _Decentraland!!
    }

@Suppress("ObjectPropertyName")
private var _Decentraland: ImageVector? = null
