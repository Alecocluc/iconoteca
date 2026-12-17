package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CodesandboxLogo: ImageVector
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
                moveTo(222.72f, 67.91f)
                lineToRelative(-88f, -48.18f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, -13.44f, 0f)
                lineToRelative(-88f, 48.17f)
                arcTo(14f, 14f, 0f, false, false, 26f, 80.18f)
                verticalLineToRelative(95.64f)
                arcToRelative(14f, 14f, 0f, false, false, 7.28f, 12.28f)
                lineToRelative(88f, 48.17f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, 13.44f, 0f)
                lineToRelative(88f, -48.17f)
                arcTo(14f, 14f, 0f, false, false, 230f, 175.82f)
                verticalLineTo(80.18f)
                arcTo(14f, 14f, 0f, false, false, 222.72f, 67.91f)
                close()
                moveTo(128f, 121.16f)
                lineTo(44.49f, 75.44f)
                lineTo(83.14f, 54.29f)
                lineToRelative(42f, 23f)
                arcToRelative(6f, 6f, 0f, false, false, 5.76f, 0f)
                lineToRelative(42f, -23f)
                lineToRelative(38.65f, 21.15f)
                close()
                moveToRelative(-1f, -90.91f)
                arcToRelative(2f, 2f, 0f, false, true, 1.92f, 0f)
                lineToRelative(31.4f, 17.2f)
                lineTo(128f, 65.16f)
                lineTo(95.63f, 47.45f)
                close()
                moveTo(38f, 175.82f)
                verticalLineToRelative(-40f)
                lineToRelative(36f, 19.7f)
                verticalLineToRelative(41.16f)
                lineTo(39f, 177.57f)
                arcTo(2f, 2f, 0f, false, true, 38f, 175.82f)
                close()
                moveToRelative(48f, 27.46f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -3.12f, -5.26f)
                lineTo(38f, 122.17f)
                verticalLineTo(85.57f)
                lineToRelative(84f, 46f)
                verticalLineTo(223f)
                close()
                moveTo(134f, 223f)
                verticalLineTo(131.56f)
                lineToRelative(84f, -46f)
                verticalLineToRelative(36.6f)
                lineToRelative(-44.88f, 24.57f)
                arcTo(6f, 6f, 0f, false, false, 170f, 152f)
                verticalLineToRelative(51.28f)
                close()
                moveToRelative(83f, -45.42f)
                lineToRelative(-35f, 19.14f)
                verticalLineTo(155.55f)
                lineToRelative(36f, -19.7f)
                verticalLineToRelative(40f)
                arcTo(2f, 2f, 0f, false, true, 217f, 177.57f)
                close()
            }
        }.build()
        return _CodesandboxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodesandboxLogo: ImageVector? = null
