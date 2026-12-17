package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Komoot: ImageVector
    get() {
        if (_Komoot != null) {
            return _Komoot!!
        }
        _Komoot = ImageVector.Builder(
            name = "Komoot",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.8f, 14.829f)
                lineToRelative(2.2f, -3.43f)
                lineToRelative(2.2f, 3.43f)
                lineToRelative(5.962f, 5.962f)
                arcTo(11.946f, 11.946f, 0f, false, true, 12f, 24f)
                curveToRelative(-3.043f, 0f, -5.935f, -1.14f, -8.162f, -3.209f)
                close()
                moveTo(0f, 12f)
                curveTo(0f, 5.385f, 5.385f, 0f, 12f, 0f)
                curveToRelative(6.62f, 0f, 12f, 5.385f, 12f, 12f)
                curveToRelative(0f, 2.663f, -0.855f, 5.175f, -2.469f, 7.284f)
                lineToRelative(-6.018f, -6.018f)
                curveToRelative(0.15f, -0.412f, 0.226f, -0.839f, 0.226f, -1.27f)
                arcTo(3.743f, 3.743f, 0f, false, false, 12f, 8.257f)
                arcToRelative(3.743f, 3.743f, 0f, false, false, -3.739f, 3.739f)
                curveToRelative(0f, 0.431f, 0.075f, 0.858f, 0.226f, 1.27f)
                lineToRelative(-6.018f, 6.018f)
                arcTo(11.865f, 11.865f, 0f, false, true, 0f, 12f)
                close()
            }
        }.build()
        return _Komoot!!
    }

@Suppress("ObjectPropertyName")
private var _Komoot: ImageVector? = null
