package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoxCheckmark32: ImageVector
    get() {
        if (_BoxCheckmark32 != null) {
            return _BoxCheckmark32!!
        }
        _BoxCheckmark32 = ImageVector.Builder(
            name = "BoxCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.62f, 2.55f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3.24f, 0f)
                lineTo(11.3f, 3.74f)
                lineToRelative(13f, 5f)
                lineTo(28.79f, 7f)
                curveToRelative(-0.26f, -0.2f, -0.55f, -0.38f, -0.87f, -0.5f)
                lineToRelative(-10.3f, -3.96f)
                close()
                moveToRelative(3.9f, 7.26f)
                lineToRelative(-13f, -5f)
                lineToRelative(-4.44f, 1.7f)
                curveToRelative(-0.32f, 0.12f, -0.6f, 0.3f, -0.87f, 0.5f)
                lineTo(16f, 11.93f)
                lineToRelative(5.51f, -2.12f)
                close()
                moveTo(2f, 9.55f)
                curveToRelative(0f, -0.29f, 0.04f, -0.56f, 0.1f, -0.82f)
                lineTo(15f, 13.69f)
                verticalLineToRelative(5.18f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, 0f, 8.26f)
                verticalLineToRelative(2.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.62f, -0.18f)
                lineToRelative(-10.3f, -3.96f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 22.45f)
                verticalLineTo(9.55f)
                close()
                moveTo(23f, 14f)
                curveToRelative(2.83f, 0f, 5.35f, 1.3f, 7f, 3.34f)
                verticalLineToRelative(-7.8f)
                curveToRelative(0f, -0.28f, -0.04f, -0.55f, -0.1f, -0.81f)
                lineTo(17f, 13.69f)
                verticalLineToRelative(2.6f)
                arcTo(8.97f, 8.97f, 0f, false, true, 23f, 14f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(-0.72f, 11.03f)
                lineToRelative(5.25f, -5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-4.72f, 4.72f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _BoxCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _BoxCheckmark32: ImageVector? = null
