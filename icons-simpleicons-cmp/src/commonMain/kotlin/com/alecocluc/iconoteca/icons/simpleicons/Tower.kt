package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tower: ImageVector
    get() {
        if (_Tower != null) {
            return _Tower!!
        }
        _Tower = ImageVector.Builder(
            name = "Tower",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.733f, 11.831f)
                curveToRelative(0.324f, 0f, 0.442f, 0.028f, 0.564f, 0.084f)
                arcToRelative(0.732f, 0.732f, 0f, false, true, 0.3f, 0.249f)
                curveToRelative(0.077f, 0.11f, 0.126f, 0.22f, 0.186f, 0.538f)
                lineToRelative(0.265f, 1.415f)
                lineToRelative(0.015f, 0.081f)
                horizontalLineTo(2.937f)
                lineToRelative(0.015f, -0.08f)
                lineToRelative(0.265f, -1.416f)
                curveToRelative(0.06f, -0.318f, 0.109f, -0.429f, 0.186f, -0.538f)
                arcToRelative(0.732f, 0.732f, 0f, false, true, 0.3f, -0.25f)
                curveToRelative(0.122f, -0.055f, 0.24f, -0.083f, 0.564f, -0.083f)
                close()
                moveToRelative(1.149f, 3.052f)
                lineToRelative(-1.227f, 1.743f)
                curveToRelative(-0.174f, 0.246f, -0.248f, 0.325f, -0.343f, 0.401f)
                arcToRelative(0.894f, 0.894f, 0f, false, true, -0.315f, 0.163f)
                curveToRelative(-0.117f, 0.034f, -0.224f, 0.05f, -0.525f, 0.05f)
                horizontalLineTo(5.528f)
                curveToRelative(-0.301f, 0f, -0.408f, -0.016f, -0.525f, -0.05f)
                arcToRelative(0.894f, 0.894f, 0f, false, true, -0.315f, -0.163f)
                curveToRelative(-0.095f, -0.076f, -0.169f, -0.155f, -0.343f, -0.401f)
                lineToRelative(-1.227f, -1.743f)
                lineToRelative(-0.007f, -0.01f)
                horizontalLineToRelative(17.778f)
                arcToRelative(1.073f, 1.073f, 0f, false, true, -0.007f, 0.01f)
                close()
                moveTo(2.232f, 0f)
                horizontalLineToRelative(19.536f)
                curveToRelative(0.482f, 0f, 0.657f, 0.05f, 0.834f, 0.144f)
                arcToRelative(0.983f, 0.983f, 0f, false, true, 0.408f, 0.41f)
                curveToRelative(0.095f, 0.176f, 0.145f, 0.35f, 0.145f, 0.833f)
                verticalLineToRelative(0.945f)
                curveToRelative(0f, 0.482f, -0.05f, 0.657f, -0.145f, 0.833f)
                arcToRelative(0.983f, 0.983f, 0f, false, true, -0.408f, 0.409f)
                curveToRelative(-0.177f, 0.094f, -0.352f, 0.144f, -0.834f, 0.144f)
                horizontalLineTo(2.232f)
                curveToRelative(-0.482f, 0f, -0.657f, -0.05f, -0.834f, -0.144f)
                arcToRelative(0.983f, 0.983f, 0f, false, true, -0.408f, -0.41f)
                curveToRelative(-0.095f, -0.175f, -0.145f, -0.35f, -0.145f, -0.832f)
                verticalLineToRelative(-0.945f)
                curveTo(0.845f, 0.904f, 0.895f, 0.73f, 0.99f, 0.553f)
                arcToRelative(0.983f, 0.983f, 0f, false, true, 0.408f, -0.409f)
                curveTo(1.575f, 0.05f, 1.75f, 0f, 2.232f, 0f)
                close()
                moveToRelative(5.273f, 4.733f)
                lineToRelative(1.028f, 6.422f)
                horizontalLineTo(4.637f)
                lineTo(2.75f, 4.731f)
                close()
                moveToRelative(8.651f, 0f)
                lineToRelative(-1.088f, 6.422f)
                horizontalLineTo(9.209f)
                lineTo(8.121f, 4.732f)
                close()
                moveToRelative(5.094f, 0.002f)
                lineToRelative(-1.88f, 6.422f)
                horizontalLineTo(15.74f)
                lineToRelative(1.025f, -6.423f)
                close()
                moveTo(8.106f, 18.254f)
                arcToRelative(17.992f, 17.992f, 0f, false, true, 1.567f, 5.45f)
                arcToRelative(0.338f, 0.338f, 0f, false, false, 0.335f, 0.296f)
                horizontalLineToRelative(3.972f)
                curveToRelative(0.17f, 0f, 0.313f, -0.127f, 0.334f, -0.296f)
                arcToRelative(17.993f, 17.993f, 0f, false, true, 1.567f, -5.45f)
                close()
            }
        }.build()
        return _Tower!!
    }

@Suppress("ObjectPropertyName")
private var _Tower: ImageVector? = null
