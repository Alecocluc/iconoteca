package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CodesandboxLogo: ImageVector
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
                moveTo(225.6f, 62.65f)
                lineToRelative(-88f, -48.18f)
                arcToRelative(19.91f, 19.91f, 0f, false, false, -19.2f, 0f)
                lineToRelative(-88f, 48.17f)
                arcTo(20f, 20f, 0f, false, false, 20f, 80.19f)
                verticalLineToRelative(95.62f)
                arcToRelative(20f, 20f, 0f, false, false, 10.4f, 17.55f)
                lineToRelative(88f, 48.17f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 19.2f, 0f)
                lineToRelative(88f, -48.18f)
                arcTo(20f, 20f, 0f, false, false, 236f, 175.81f)
                verticalLineTo(80.19f)
                arcTo(20f, 20f, 0f, false, false, 225.6f, 62.65f)
                close()
                moveTo(164f, 152f)
                verticalLineToRelative(47.72f)
                lineToRelative(-24f, 13.14f)
                verticalLineTo(135.11f)
                lineToRelative(72f, -39.42f)
                verticalLineToRelative(22.92f)
                lineToRelative(-41.76f, 22.86f)
                arcTo(12f, 12f, 0f, false, false, 164f, 152f)
                close()
                moveTo(85.76f, 141.47f)
                lineTo(44f, 118.61f)
                verticalLineTo(95.69f)
                lineToRelative(72f, 39.42f)
                verticalLineToRelative(77.75f)
                lineTo(92f, 199.72f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 85.76f, 141.47f)
                close()
                moveTo(83.14f, 61.13f)
                lineToRelative(39.1f, 21.4f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 11.52f, 0f)
                lineToRelative(39.1f, -21.4f)
                lineTo(199f, 75.45f)
                lineToRelative(-71f, 38.87f)
                lineTo(57f, 75.45f)
                close()
                moveTo(128f, 36.57f)
                lineToRelative(19.87f, 10.88f)
                lineTo(128f, 58.33f)
                lineTo(108.13f, 47.45f)
                close()
                moveTo(44f, 146f)
                lineToRelative(24f, 13.14f)
                verticalLineToRelative(27.47f)
                lineTo(44f, 173.44f)
                close()
                moveToRelative(144f, 40.61f)
                verticalLineTo(159.11f)
                lineTo(212f, 146f)
                verticalLineToRelative(27.47f)
                close()
            }
        }.build()
        return _CodesandboxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodesandboxLogo: ImageVector? = null
