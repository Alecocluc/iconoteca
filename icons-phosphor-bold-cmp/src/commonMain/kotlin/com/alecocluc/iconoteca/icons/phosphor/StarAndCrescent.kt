package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.StarAndCrescent: ImageVector
    get() {
        if (_StarAndCrescent != null) {
            return _StarAndCrescent!!
        }
        _StarAndCrescent = ImageVector.Builder(
            name = "StarAndCrescent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(157.46f, 195.72f)
                arcToRelative(76f, 76f, 0f, false, true, 0f, -135.44f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -21.37f)
                arcToRelative(100f, 100f, 0f, true, false, 0f, 178.18f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -21.37f)
                close()
                moveTo(112f, 204f)
                arcToRelative(76f, 76f, 0f, false, true, 0f, -152f)
                arcToRelative(77.2f, 77.2f, 0f, false, true, 13.57f, 1.19f)
                arcToRelative(100.14f, 100.14f, 0f, false, false, 0f, 149.62f)
                arcTo(77.2f, 77.2f, 0f, false, true, 112f, 204f)
                close()
                moveToRelative(136.75f, -87f)
                lineTo(224.47f, 106.5f)
                lineToRelative(-2.12f, -27.42f)
                arcToRelative(12f, 12f, 0f, false, false, -21.22f, -6.72f)
                lineToRelative(-17f, 20.58f)
                lineToRelative(-25.26f, -6.25f)
                arcToRelative(12f, 12f, 0f, false, false, -13.22f, 17.73f)
                lineTo(159.54f, 128f)
                lineToRelative(-13.88f, 23.58f)
                arcToRelative(12f, 12f, 0f, false, false, 13.22f, 17.73f)
                lineToRelative(25.26f, -6.25f)
                lineToRelative(17f, 20.58f)
                arcToRelative(12f, 12f, 0f, false, false, 9.26f, 4.36f)
                arcToRelative(11.88f, 11.88f, 0f, false, false, 3.62f, -0.56f)
                arcToRelative(12f, 12f, 0f, false, false, 8.34f, -10.52f)
                lineToRelative(2.12f, -27.42f)
                lineTo(248.75f, 139f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -22f)
                close()
                moveToRelative(-40.44f, 13.35f)
                arcToRelative(12f, 12f, 0f, false, false, -7.21f, 10.09f)
                lineToRelative(-0.39f, 5f)
                lineTo(197.84f, 142f)
                arcToRelative(12f, 12f, 0f, false, false, -9.25f, -4.36f)
                arcToRelative(11.76f, 11.76f, 0f, false, false, -2.88f, 0.35f)
                lineToRelative(-4.89f, 1.21f)
                lineToRelative(3f, -5.07f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -12.18f)
                lineToRelative(-3f, -5.07f)
                lineToRelative(4.89f, 1.21f)
                arcToRelative(12f, 12f, 0f, false, false, 12.13f, -4f)
                lineToRelative(2.87f, -3.48f)
                lineToRelative(0.39f, 5f)
                arcToRelative(12f, 12f, 0f, false, false, 7.21f, 10.09f)
                lineToRelative(5.4f, 2.33f)
                close()
            }
        }.build()
        return _StarAndCrescent!!
    }

@Suppress("ObjectPropertyName")
private var _StarAndCrescent: ImageVector? = null
