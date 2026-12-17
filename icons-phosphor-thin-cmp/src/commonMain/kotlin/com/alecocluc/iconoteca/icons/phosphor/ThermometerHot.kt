package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ThermometerHot: ImageVector
    get() {
        if (_ThermometerHot != null) {
            return _ThermometerHot!!
        }
        _ThermometerHot = ImageVector.Builder(
            name = "ThermometerHot",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180.71f, 78.27f)
                arcToRelative(4f, 4f, 0f, false, true, 1f, -5.56f)
                curveToRelative(9.12f, -6.3f, 23.42f, -6.3f, 32.54f, 0f)
                curveToRelative(6.36f, 4.38f, 17.1f, 4.38f, 23.46f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 4.54f, 6.58f)
                arcToRelative(30.4f, 30.4f, 0f, false, true, -32.54f, 0f)
                curveToRelative(-6.36f, -4.38f, -17.1f, -4.38f, -23.46f, 0f)
                arcTo(4f, 4f, 0f, false, true, 180.71f, 78.27f)
                close()
                moveToRelative(57f, 26.44f)
                curveToRelative(-6.36f, 4.38f, -17.1f, 4.38f, -23.46f, 0f)
                curveToRelative(-9.12f, -6.3f, -23.42f, -6.3f, -32.54f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 4.54f, 6.58f)
                curveToRelative(6.36f, -4.38f, 17.1f, -4.38f, 23.46f, 0f)
                arcToRelative(30.4f, 30.4f, 0f, false, false, 32.54f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4.54f, -6.58f)
                close()
                moveTo(148f, 184f)
                arcToRelative(28f, 28f, 0f, true, true, -32f, -27.71f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(156.29f)
                arcTo(28f, 28f, 0f, false, true, 148f, 184f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, 20f)
                arcTo(20f, 20f, 0f, false, false, 140f, 184f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(60f, 60f, 0f, true, true, -96f, -48f)
                verticalLineTo(48f)
                arcToRelative(36f, 36f, 0f, false, true, 72f, 0f)
                verticalLineToRelative(88f)
                arcTo(60.06f, 60.06f, 0f, false, true, 180f, 184f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, -22.29f, -42.68f)
                arcTo(4f, 4f, 0f, false, true, 148f, 138f)
                verticalLineTo(48f)
                arcToRelative(28f, 28f, 0f, false, false, -56f, 0f)
                verticalLineToRelative(90f)
                arcToRelative(4f, 4f, 0f, false, true, -1.71f, 3.28f)
                arcTo(52f, 52f, 0f, true, false, 172f, 184f)
                close()
            }
        }.build()
        return _ThermometerHot!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerHot: ImageVector? = null
