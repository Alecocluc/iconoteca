package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileDoc: ImageVector
    get() {
        if (_FileDoc != null) {
            return _FileDoc!!
        }
        _FileDoc = ImageVector.Builder(
            name = "FileDoc",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 140f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, -80f)
                close()
                moveToRelative(0f, 56f)
                horizontalLineTo(44f)
                verticalLineTo(164f)
                horizontalLineToRelative(4f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                close()
                moveToRelative(180.3f, -3.8f)
                arcToRelative(12f, 12f, 0f, false, true, 0.37f, 17f)
                arcTo(34f, 34f, 0f, false, true, 204f, 220f)
                curveToRelative(-19.85f, 0f, -36f, -17.94f, -36f, -40f)
                reflectiveCurveToRelative(16.15f, -40f, 36f, -40f)
                arcToRelative(34f, 34f, 0f, false, true, 24.67f, 10.83f)
                arcToRelative(12f, 12f, 0f, false, true, -17.34f, 16.6f)
                arcTo(10.27f, 10.27f, 0f, false, false, 204f, 164f)
                curveToRelative(-6.5f, 0f, -12f, 7.33f, -12f, 16f)
                reflectiveCurveToRelative(5.5f, 16f, 12f, 16f)
                arcToRelative(10.27f, 10.27f, 0f, false, false, 7.33f, -3.43f)
                arcTo(12f, 12f, 0f, false, true, 228.3f, 192.2f)
                close()
                moveTo(128f, 140f)
                curveToRelative(-19.85f, 0f, -36f, 17.94f, -36f, 40f)
                reflectiveCurveToRelative(16.15f, 40f, 36f, 40f)
                reflectiveCurveToRelative(36f, -17.94f, 36f, -40f)
                reflectiveCurveTo(147.85f, 140f, 128f, 140f)
                close()
                moveToRelative(0f, 56f)
                curveToRelative(-6.5f, 0f, -12f, -7.33f, -12f, -16f)
                reflectiveCurveToRelative(5.5f, -16f, 12f, -16f)
                reflectiveCurveToRelative(12f, 7.33f, 12f, 16f)
                reflectiveCurveTo(134.5f, 196f, 128f, 196f)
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
                arcToRelative(12f, 12f, 0f, false, false, -3.51f, -8.48f)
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
        return _FileDoc!!
    }

@Suppress("ObjectPropertyName")
private var _FileDoc: ImageVector? = null
