package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CodesandboxLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(32f, 125.73f)
                lineTo(80f, 152f)
                verticalLineToRelative(54.84f)
                lineToRelative(-43.84f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, -4.16f, -7f)
                close()
                moveTo(176f, 152f)
                verticalLineToRelative(54.84f)
                lineToRelative(43.84f, -24f)
                arcToRelative(8f, 8f, 0f, false, false, 4.16f, -7f)
                verticalLineToRelative(-50.1f)
                close()
                moveTo(124.16f, 25f)
                lineToRelative(-41f, 22.46f)
                horizontalLineToRelative(0f)
                lineTo(128f, 72f)
                lineToRelative(44.86f, -24.56f)
                lineTo(131.84f, 25f)
                arcTo(8f, 8f, 0f, false, false, 124.16f, 25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.68f, 66.15f)
                lineTo(135.68f, 18f)
                arcToRelative(15.94f, 15.94f, 0f, false, false, -15.36f, 0f)
                lineToRelative(-88f, 48.18f)
                arcToRelative(16f, 16f, 0f, false, false, -8.32f, 14f)
                verticalLineToRelative(95.64f)
                arcToRelative(16f, 16f, 0f, false, false, 8.32f, 14f)
                lineToRelative(88f, 48.17f)
                arcToRelative(15.88f, 15.88f, 0f, false, false, 15.36f, 0f)
                lineToRelative(88f, -48.17f)
                arcToRelative(16f, 16f, 0f, false, false, 8.32f, -14f)
                verticalLineTo(80.18f)
                arcTo(16f, 16f, 0f, false, false, 223.68f, 66.15f)
                close()
                moveTo(168f, 152f)
                verticalLineToRelative(50.09f)
                lineToRelative(-32f, 17.52f)
                verticalLineTo(132.74f)
                lineToRelative(80f, -43.8f)
                verticalLineToRelative(32f)
                lineToRelative(-43.84f, 24f)
                arcTo(8f, 8f, 0f, false, false, 168f, 152f)
                close()
                moveToRelative(-84.16f, -7f)
                lineTo(40f, 121f)
                verticalLineToRelative(-32f)
                lineToRelative(80f, 43.8f)
                verticalLineToRelative(86.87f)
                lineTo(88f, 202.09f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 83.84f, 145f)
                close()
                moveToRelative(-0.7f, -88.41f)
                lineToRelative(41f, 22.45f)
                arcToRelative(8f, 8f, 0f, false, false, 7.68f, 0f)
                lineToRelative(41f, -22.45f)
                lineToRelative(34.48f, 18.87f)
                lineTo(128f, 118.88f)
                lineTo(48.66f, 75.44f)
                close()
                moveTo(128f, 32f)
                horizontalLineToRelative(0f)
                lineToRelative(28.2f, 15.44f)
                lineTo(128f, 62.89f)
                lineTo(99.8f, 47.45f)
                close()
                moveTo(40f, 139.22f)
                lineToRelative(32f, 17.52f)
                verticalLineToRelative(36.59f)
                lineTo(40f, 175.82f)
                close()
                moveToRelative(144f, 54.11f)
                verticalLineTo(156.74f)
                lineToRelative(32f, -17.52f)
                verticalLineToRelative(36.6f)
                close()
            }
        }.build()
        return _CodesandboxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodesandboxLogo: ImageVector? = null
