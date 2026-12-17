package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarThreeQuarter12: ImageVector
    get() {
        if (_StarThreeQuarter12 != null) {
            return _StarThreeQuarter12!!
        }
        _StarThreeQuarter12 = ImageVector.Builder(
            name = "StarThreeQuarter12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.72f, 1.55f)
                lineTo(7.83f, 3.8f)
                lineToRelative(2.49f, 0.36f)
                curveToRelative(0.65f, 0.1f, 0.91f, 0.9f, 0.44f, 1.36f)
                lineToRelative(-1.8f, 1.76f)
                lineToRelative(0.43f, 2.47f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -1.17f, 0.85f)
                lineTo(6f, 9.43f)
                lineTo(3.78f, 10.6f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -1.16f, -0.85f)
                lineToRelative(0.42f, -2.47f)
                lineToRelative(-1.8f, -1.76f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.45f, -1.36f)
                lineToRelative(2.48f, -0.36f)
                lineToRelative(1.11f, -2.25f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 1.44f, 0f)
                close()
                moveTo(7f, 8.82f)
                lineToRelative(1.33f, 0.7f)
                lineToRelative(-0.37f, -2.18f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.23f, -0.7f)
                lineToRelative(1.58f, -1.55f)
                lineToRelative(-2.19f, -0.32f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -0.58f, -0.4f)
                verticalLineToRelative(4.45f)
                close()
            }
        }.build()
        return _StarThreeQuarter12!!
    }

@Suppress("ObjectPropertyName")
private var _StarThreeQuarter12: ImageVector? = null
