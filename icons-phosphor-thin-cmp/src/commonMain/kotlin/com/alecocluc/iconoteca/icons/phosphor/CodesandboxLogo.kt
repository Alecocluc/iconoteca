package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CodesandboxLogo: ImageVector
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
                moveTo(221.76f, 69.66f)
                lineToRelative(-88f, -48.18f)
                arcToRelative(12f, 12f, 0f, false, false, -11.52f, 0f)
                lineToRelative(-88f, 48.18f)
                arcTo(12f, 12f, 0f, false, false, 28f, 80.18f)
                verticalLineToRelative(95.64f)
                arcToRelative(12f, 12f, 0f, false, false, 6.24f, 10.52f)
                lineToRelative(88f, 48.18f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 11.52f, 0f)
                lineToRelative(88f, -48.18f)
                arcTo(12f, 12f, 0f, false, false, 228f, 175.82f)
                verticalLineTo(80.18f)
                arcTo(12f, 12f, 0f, false, false, 221.76f, 69.66f)
                close()
                moveTo(128f, 123.44f)
                lineToRelative(-87.67f, -48f)
                lineTo(83.14f, 52f)
                lineToRelative(42.94f, 23.5f)
                arcToRelative(4f, 4f, 0f, false, false, 3.84f, 0f)
                lineTo(172.86f, 52f)
                lineToRelative(42.81f, 23.43f)
                close()
                moveTo(126.08f, 28.5f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 3.84f, 0f)
                lineToRelative(34.61f, 19f)
                lineTo(128f, 67.44f)
                lineToRelative(-36.53f, -20f)
                close()
                moveTo(36f, 175.82f)
                verticalLineTo(132.47f)
                lineToRelative(40f, 21.9f)
                verticalLineToRelative(45.72f)
                lineTo(38.08f, 179.33f)
                arcTo(4f, 4f, 0f, false, true, 36f, 175.82f)
                close()
                moveToRelative(48f, 28.65f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -2.08f, -3.51f)
                lineTo(36f, 123.35f)
                verticalLineTo(82.19f)
                lineToRelative(88f, 48.18f)
                verticalLineToRelative(96f)
                close()
                moveToRelative(48f, 21.89f)
                verticalLineToRelative(-96f)
                lineToRelative(88f, -48.18f)
                verticalLineToRelative(41.16f)
                lineToRelative(-45.92f, 25.14f)
                arcTo(4f, 4f, 0f, false, false, 172f, 152f)
                verticalLineToRelative(52.47f)
                close()
                moveToRelative(85.92f, -47f)
                lineTo(180f, 200.09f)
                verticalLineTo(154.37f)
                lineToRelative(40f, -21.9f)
                verticalLineToRelative(43.35f)
                arcTo(4f, 4f, 0f, false, true, 217.92f, 179.33f)
                close()
            }
        }.build()
        return _CodesandboxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodesandboxLogo: ImageVector? = null
