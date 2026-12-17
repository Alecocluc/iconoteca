package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ToiletPaper: ImageVector
    get() {
        if (_ToiletPaper != null) {
            return _ToiletPaper!!
        }
        _ToiletPaper = ImageVector.Builder(
            name = "ToiletPaper",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 120f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 72f, 120f)
                close()
                moveToRelative(164f, 0f)
                verticalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(168.86f)
                curveToRelative(-7.9f, 21.4f, -21f, 35.14f, -36f, 35.14f)
                curveToRelative(-24.67f, 0f, -44f, -36.9f, -44f, -84f)
                reflectiveCurveTo(39.33f, 36f, 64f, 36f)
                horizontalLineTo(192f)
                curveTo(216.67f, 36f, 236f, 72.9f, 236f, 120f)
                close()
                moveToRelative(-136f, 0f)
                curveToRelative(0f, -41.2f, -16.49f, -76f, -36f, -76f)
                reflectiveCurveTo(28f, 78.8f, 28f, 120f)
                reflectiveCurveToRelative(16.49f, 76f, 36f, 76f)
                reflectiveCurveTo(100f, 161.2f, 100f, 120f)
                close()
                moveToRelative(128f, 88f)
                verticalLineTo(124f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(228f)
                curveToRelative(-1f, -39.42f, -17.07f, -72f, -35.95f, -72f)
                horizontalLineTo(83.05f)
                curveToRelative(14.29f, 12.8f, 24.14f, 39.76f, 24.9f, 72f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(108f)
                verticalLineToRelative(84f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(224f)
                arcTo(4f, 4f, 0f, false, false, 228f, 208f)
                close()
                moveToRelative(-52f, -92f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _ToiletPaper!!
    }

@Suppress("ObjectPropertyName")
private var _ToiletPaper: ImageVector? = null
