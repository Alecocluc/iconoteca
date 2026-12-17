package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CodesandboxLogo: ImageVector
    get() {
        if (_CodesandboxLogo != null) {
            return _CodesandboxLogo!!
        }
        _CodesandboxLogo = ImageVector.Builder(
            name = "CodesandboxLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.89f, 72.25f)
                verticalLineToRelative(0f)
                lineToRelative(0f, 0f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, -6.18f, -6.06f)
                lineTo(135.68f, 18f)
                arcToRelative(15.94f, 15.94f, 0f, false, false, -15.36f, 0f)
                lineToRelative(-88f, 48.18f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, -6.18f, 6.06f)
                lineToRelative(0f, 0f)
                verticalLineToRelative(0f)
                arcTo(16f, 16f, 0f, false, false, 24f, 80.18f)
                verticalLineToRelative(95.64f)
                arcToRelative(16f, 16f, 0f, false, false, 8.32f, 14f)
                lineToRelative(88f, 48.17f)
                arcToRelative(15.88f, 15.88f, 0f, false, false, 15.36f, 0f)
                lineToRelative(88f, -48.17f)
                arcToRelative(16f, 16f, 0f, false, false, 8.32f, -14f)
                verticalLineTo(80.18f)
                arcTo(16f, 16f, 0f, false, false, 229.89f, 72.25f)
                close()
                moveTo(120f, 219.61f)
                lineTo(88f, 202.09f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -4.16f, -7f)
                lineTo(40f, 121f)
                verticalLineToRelative(-32f)
                lineToRelative(80f, 43.8f)
                close()
                moveToRelative(8f, -100.73f)
                lineTo(48.66f, 75.44f)
                lineTo(83.14f, 56.57f)
                lineToRelative(41f, 22.45f)
                arcToRelative(8f, 8f, 0f, false, false, 7.68f, 0f)
                lineToRelative(41f, -22.45f)
                lineToRelative(34.48f, 18.87f)
                close()
                moveToRelative(88f, 2.1f)
                lineToRelative(-43.84f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, -4.16f, 7f)
                verticalLineToRelative(50.09f)
                lineToRelative(-32f, 17.52f)
                verticalLineTo(132.74f)
                lineToRelative(80f, -43.8f)
                close()
            }
        }.build()
        return _CodesandboxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodesandboxLogo: ImageVector? = null
