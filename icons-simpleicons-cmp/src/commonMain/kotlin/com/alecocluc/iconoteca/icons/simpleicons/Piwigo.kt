package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Piwigo: ImageVector
    get() {
        if (_Piwigo != null) {
            return _Piwigo!!
        }
        _Piwigo = ImageVector.Builder(
            name = "Piwigo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.712f, 12.777f)
                arcTo(4.713f, 4.713f, 0f, false, true, 12f, 17.49f)
                arcToRelative(4.713f, 4.713f, 0f, false, true, -4.713f, -4.713f)
                arcTo(4.713f, 4.713f, 0f, false, true, 12f, 8.066f)
                arcToRelative(4.713f, 4.713f, 0f, false, true, 4.712f, 4.711f)
                close()
                moveToRelative(2.4f, -12.776f)
                curveToRelative(-2.572f, 0.058f, -2.358f, 1.544f, -8.237f, 1.555f)
                horizontalLineToRelative(-4.15f)
                arcTo(5.947f, 5.947f, 0f, false, false, 0.777f, 7.503f)
                verticalLineToRelative(10.55f)
                arcTo(5.947f, 5.947f, 0f, false, false, 6.725f, 24f)
                horizontalLineToRelative(10.55f)
                arcToRelative(5.947f, 5.947f, 0f, false, false, 5.948f, -5.947f)
                verticalLineTo(4.081f)
                lineToRelative(-0.008f, -0.018f)
                curveToRelative(0f, -0.014f, 0.004f, -0.028f, 0.004f, -0.043f)
                curveToRelative(0f, -2.227f, -1.88f, -4.02f, -4.108f, -4.02f)
                close()
                moveToRelative(0.09f, 2.545f)
                arcToRelative(1.409f, 1.409f, 0f, false, true, 1.407f, 1.41f)
                arcTo(1.409f, 1.409f, 0f, false, true, 19.2f, 5.364f)
                arcToRelative(1.409f, 1.409f, 0f, false, true, -1.41f, -1.408f)
                arcToRelative(1.409f, 1.409f, 0f, false, true, 1.41f, -1.41f)
                close()
                moveTo(12f, 6.12f)
                arcToRelative(6.656f, 6.656f, 0f, false, true, 6.656f, 6.655f)
                arcTo(6.656f, 6.656f, 0f, false, true, 12f, 19.434f)
                arcToRelative(6.656f, 6.656f, 0f, false, true, -6.656f, -6.657f)
                arcTo(6.656f, 6.656f, 0f, false, true, 12f, 6.122f)
                close()
            }
        }.build()
        return _Piwigo!!
    }

@Suppress("ObjectPropertyName")
private var _Piwigo: ImageVector? = null
