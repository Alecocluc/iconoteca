package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FilePng: ImageVector
    get() {
        if (_FilePng != null) {
            return _FilePng!!
        }
        _FilePng = ImageVector.Builder(
            name = "FilePng",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(56f, 140f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -64f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(52f)
                verticalLineTo(164f)
                horizontalLineToRelative(4f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(176f, 20.87f)
                arcToRelative(12f, 12f, 0f, false, true, -3.33f, 8.3f)
                arcTo(34f, 34f, 0f, false, true, 204f, 220f)
                curveToRelative(-19.85f, 0f, -36f, -17.95f, -36f, -40f)
                reflectiveCurveToRelative(16.15f, -40f, 36f, -40f)
                arcToRelative(33.39f, 33.39f, 0f, false, true, 18.71f, 5.8f)
                arcToRelative(12f, 12f, 0f, true, true, -13.42f, 19.89f)
                arcTo(9.39f, 9.39f, 0f, false, false, 204f, 164f)
                curveToRelative(-6.5f, 0f, -12f, 7.33f, -12f, 16f)
                reflectiveCurveToRelative(5.5f, 16f, 12f, 16f)
                arcToRelative(9f, 9f, 0f, false, false, 2.7f, -0.42f)
                arcTo(12f, 12f, 0f, false, true, 216f, 176f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
                moveTo(160f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -8.34f, 11.43f)
                arcTo(12.15f, 12.15f, 0f, false, true, 148f, 220f)
                arcToRelative(12f, 12f, 0f, false, true, -9.76f, -5f)
                lineTo(120f, 189.44f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 21.76f, -7f)
                lineTo(136f, 170.55f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(48f, 120f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(44f)
                horizontalLineToRelative(76f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -3.51f, -8.49f)
                lineToRelative(-56f, -56f)
                arcTo(12f, 12f, 0f, false, false, 152f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineToRelative(68f)
                arcTo(12f, 12f, 0f, false, false, 48f, 120f)
                close()
                moveTo(160f, 57f)
                lineToRelative(23f, 23f)
                horizontalLineTo(160f)
                close()
            }
        }.build()
        return _FilePng!!
    }

@Suppress("ObjectPropertyName")
private var _FilePng: ImageVector? = null
