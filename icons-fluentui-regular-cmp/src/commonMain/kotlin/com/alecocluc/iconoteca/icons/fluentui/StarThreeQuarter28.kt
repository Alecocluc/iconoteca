package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarThreeQuarter28: ImageVector
    get() {
        if (_StarThreeQuarter28 != null) {
            return _StarThreeQuarter28!!
        }
        _StarThreeQuarter28 = ImageVector.Builder(
            name = "StarThreeQuarter28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.3f, 3.9f)
                lineTo(18f, 9.37f)
                lineToRelative(6.01f, 0.87f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, 0.8f, 2.48f)
                lineToRelative(-4.35f, 4.24f)
                lineToRelative(1.03f, 6f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -2.1f, 1.52f)
                lineTo(14f, 21.64f)
                lineToRelative(-5.38f, 2.83f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -2.1f, -1.52f)
                lineToRelative(1.02f, -6f)
                lineToRelative(-4.35f, -4.24f)
                curveToRelative(-0.86f, -0.84f, -0.39f, -2.3f, 0.8f, -2.48f)
                lineToRelative(6.02f, -0.87f)
                lineToRelative(2.7f, -5.45f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, 2.6f, 0f)
                close()
                moveToRelative(1.7f, 6.6f)
                verticalLineToRelative(11.03f)
                lineToRelative(3f, 1.57f)
                lineToRelative(-1.02f, -5.92f)
                curveToRelative(-0.08f, -0.47f, 0.07f, -0.95f, 0.41f, -1.28f)
                lineToRelative(4.3f, -4.2f)
                lineToRelative(-5.94f, -0.86f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -0.75f, -0.35f)
                close()
            }
        }.build()
        return _StarThreeQuarter28!!
    }

@Suppress("ObjectPropertyName")
private var _StarThreeQuarter28: ImageVector? = null
