package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Thestorygraph: ImageVector
    get() {
        if (_Thestorygraph != null) {
            return _Thestorygraph!!
        }
        _Thestorygraph = ImageVector.Builder(
            name = "Thestorygraph",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.1722f, 0.6246f)
                arcToRelative(0.6788f, 0.6788f, 0f, false, false, -0.1314f, 0.0252f)
                lineTo(14.095f, 1.818f)
                curveToRelative(-0.3504f, 0.1039f, -0.545f, 0.4673f, -0.4413f, 0.8178f)
                lineToRelative(5.1137f, 17.3544f)
                curveToRelative(0.104f, 0.3505f, 0.4673f, 0.5452f, 0.8178f, 0.4414f)
                lineToRelative(3.9455f, -1.1553f)
                curveToRelative(0.3504f, -0.1038f, 0.5451f, -0.4673f, 0.4413f, -0.8178f)
                lineTo(18.8584f, 1.0911f)
                arcToRelative(0.6522f, 0.6522f, 0f, false, false, -0.6862f, -0.4665f)
                close()
                moveTo(0.662f, 1.0522f)
                curveToRelative(-0.3634f, 0f, -0.6619f, 0.2986f, -0.6619f, 0.662f)
                verticalLineToRelative(18.0944f)
                curveToRelative(0f, 0.3634f, 0.2985f, 0.6619f, 0.662f, 0.6619f)
                horizontalLineToRelative(4.1143f)
                curveToRelative(0.3634f, 0f, 0.6619f, -0.2985f, 0.6619f, -0.662f)
                verticalLineTo(1.7143f)
                curveToRelative(0f, -0.3634f, -0.2985f, -0.662f, -0.6619f, -0.662f)
                close()
                moveToRelative(6.9438f, 0f)
                curveToRelative(-0.3634f, 0f, -0.662f, 0.2986f, -0.662f, 0.662f)
                verticalLineToRelative(18.0944f)
                curveToRelative(0f, 0.3634f, 0.2986f, 0.6619f, 0.662f, 0.6619f)
                horizontalLineTo(11.72f)
                curveToRelative(0.3634f, 0f, 0.649f, -0.2985f, 0.662f, -0.662f)
                verticalLineTo(1.7143f)
                curveToRelative(0f, -0.3634f, -0.2986f, -0.662f, -0.662f, -0.662f)
                close()
                moveTo(0.3634f, 21.431f)
                curveToRelative(-0.1947f, 0f, -0.3634f, 0.1558f, -0.3634f, 0.3634f)
                verticalLineToRelative(1.2202f)
                curveToRelative(0f, 0.1948f, 0.1558f, 0.3635f, 0.3634f, 0.3635f)
                horizontalLineToRelative(23.2712f)
                curveToRelative(0.1947f, 0f, 0.3635f, -0.1558f, 0.3635f, -0.3635f)
                verticalLineToRelative(-1.2202f)
                curveToRelative(0f, -0.1947f, -0.1557f, -0.3634f, -0.3635f, -0.3634f)
                close()
            }
        }.build()
        return _Thestorygraph!!
    }

@Suppress("ObjectPropertyName")
private var _Thestorygraph: ImageVector? = null
