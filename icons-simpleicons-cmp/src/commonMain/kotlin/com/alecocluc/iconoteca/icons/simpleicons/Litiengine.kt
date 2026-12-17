package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Litiengine: ImageVector
    get() {
        if (_Litiengine != null) {
            return _Litiengine!!
        }
        _Litiengine = ImageVector.Builder(
            name = "Litiengine",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0f, 12.018f)
                lineToRelative(2.09f, 2.088f)
                lineTo(11.987f, 24f)
                lineToRelative(2.146f, -2.146f)
                lineToRelative(-9.897f, -9.893f)
                lineToRelative(6.586f, -6.582f)
                lineToRelative(-2.09f, -2.089f)
                close()
                moveToRelative(13.211f, 6.624f)
                lineToRelative(2.08f, 2.078f)
                lineToRelative(5.425f, -5.422f)
                lineToRelative(-2.08f, -2.078f)
                close()
                moveTo(9.85f, 2.151f)
                lineToRelative(6.606f, 6.602f)
                lineTo(9.9f, 15.306f)
                lineToRelative(2.134f, 2.133f)
                lineToRelative(6.555f, -6.553f)
                lineToRelative(3.258f, 3.257f)
                lineTo(24f, 11.993f)
                lineTo(12f, 0f)
                close()
                moveToRelative(-3.276f, 9.853f)
                lineToRelative(2.035f, 2.034f)
                lineToRelative(5.453f, -5.45f)
                lineToRelative(-2.035f, -2.035f)
                close()
            }
        }.build()
        return _Litiengine!!
    }

@Suppress("ObjectPropertyName")
private var _Litiengine: ImageVector? = null
