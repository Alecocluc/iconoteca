package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoxCheckmark28: ImageVector
    get() {
        if (_BoxCheckmark28 != null) {
            return _BoxCheckmark28!!
        }
        _BoxCheckmark28 = ImageVector.Builder(
            name = "BoxCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.6f, 2.5f)
                curveToRelative(0.9f, -0.36f, 1.9f, -0.36f, 2.8f, 0f)
                lineToRelative(8.87f, 3.55f)
                curveToRelative(0.3f, 0.12f, 0.55f, 0.28f, 0.78f, 0.47f)
                lineToRelative(-4.11f, 1.65f)
                lineToRelative(-11.25f, -4.5f)
                lineToRelative(2.92f, -1.17f)
                close()
                moveTo(7.68f, 4.48f)
                lineToRelative(11.25f, 4.5f)
                lineTo(14f, 10.93f)
                lineTo(2.96f, 6.52f)
                curveToRelative(0.22f, -0.2f, 0.48f, -0.35f, 0.77f, -0.47f)
                lineToRelative(3.94f, -1.57f)
                close()
                moveTo(2.12f, 7.8f)
                curveToRelative(-0.07f, 0.25f, -0.12f, 0.52f, -0.12f, 0.8f)
                verticalLineTo(19.4f)
                curveToRelative(0f, 1.12f, 0.69f, 2.13f, 1.73f, 2.55f)
                lineToRelative(8.88f, 3.55f)
                curveToRelative(0.2f, 0.08f, 0.42f, 0.15f, 0.64f, 0.2f)
                verticalLineToRelative(-3.26f)
                arcToRelative(7.51f, 7.51f, 0f, false, true, 0f, -3.88f)
                verticalLineToRelative(-6.3f)
                lineTo(2.12f, 7.8f)
                close()
                moveTo(26f, 15.4f)
                arcToRelative(7.48f, 7.48f, 0f, false, false, -11.25f, 0.27f)
                verticalLineToRelative(-3.42f)
                lineTo(25.88f, 7.8f)
                curveToRelative(0.08f, 0.25f, 0.12f, 0.52f, 0.12f, 0.8f)
                verticalLineToRelative(6.8f)
                close()
                moveToRelative(1f, 5.09f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-7.65f, 2.85f)
                lineToRelative(5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(19f, 22.29f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _BoxCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _BoxCheckmark28: ImageVector? = null
