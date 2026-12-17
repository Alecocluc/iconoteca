package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Box32: ImageVector
    get() {
        if (_Box32 != null) {
            return _Box32!!
        }
        _Box32 = ImageVector.Builder(
            name = "Box32",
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
                lineTo(4.08f, 6.51f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 9.55f)
                verticalLineToRelative(12.9f)
                curveToRelative(0f, 1.35f, 0.83f, 2.56f, 2.08f, 3.04f)
                lineToRelative(10.3f, 3.96f)
                curveToRelative(1.04f, 0.4f, 2.2f, 0.4f, 3.24f, 0f)
                lineToRelative(10.3f, -3.96f)
                arcTo(3.25f, 3.25f, 0f, false, false, 30f, 22.45f)
                verticalLineTo(9.55f)
                curveToRelative(0f, -1.35f, -0.83f, -2.56f, -2.08f, -3.04f)
                lineToRelative(-10.3f, -3.96f)
                close()
                moveTo(15.1f, 4.42f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.8f, 0f)
                lineTo(26.2f, 8f)
                lineTo(22.5f, 9.43f)
                lineTo(12.29f, 5.5f)
                lineToRelative(2.81f, -1.08f)
                close()
                moveTo(9.5f, 6.57f)
                lineToRelative(10.21f, 3.93f)
                lineTo(16f, 11.93f)
                lineTo(5.79f, 8f)
                lineTo(9.5f, 6.57f)
                close()
                moveTo(4f, 9.46f)
                lineToRelative(11f, 4.23f)
                verticalLineToRelative(13.85f)
                lineTo(4.8f, 23.62f)
                curveToRelative(-0.48f, -0.18f, -0.8f, -0.65f, -0.8f, -1.17f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(13f, 18.08f)
                verticalLineTo(13.7f)
                lineToRelative(11f, -4.23f)
                verticalLineToRelative(12.99f)
                curveToRelative(0f, 0.52f, -0.32f, 0.99f, -0.8f, 1.17f)
                lineTo(17f, 27.54f)
                close()
            }
        }.build()
        return _Box32!!
    }

@Suppress("ObjectPropertyName")
private var _Box32: ImageVector? = null
